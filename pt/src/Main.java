//1
//        a Composite Позволяет объединять разные каналы уведомлений и отправлять сообщения сразу несколькими способами
//        b State  Действия бойца зависят от того, стоит он, находится в клинче или на земле
//        c Strategy Позволяет менять способ расчёта урона прямо во время игры


// 4
//1 Он создаёт один общий объект, от которого зависят разные части программы. Из-за этого код сложнее тестировать и менять
// 2  Strategy - мы сами выбираем нужный алгоритм State- объект сам меняет своё поведение в зависимости от текущего состояния

import java.util.Locale;

public class Main {

  //2

  interface DamageStrategy {
    int calculateDamage(Fighter attacker, Fighter defender);
  }

  static class StrikingStrategy implements DamageStrategy {
    @Override
    public int calculateDamage(Fighter attacker, Fighter defender) {
      return Math.max(0, attacker.getPower() + attacker.getTechnique()
              - defender.getDefense());
    }
  }

  static class GrapplingStrategy implements DamageStrategy {
    @Override
    public int calculateDamage(Fighter attacker, Fighter defender) {
      return Math.max(0, attacker.getPower() / 2
              + attacker.getTechnique() * 2 - defender.getDefense() / 2);
    }
  }

  static class SubmissionStrategy implements DamageStrategy {
    @Override
    public int calculateDamage(Fighter attacker, Fighter defender) {
      return Math.max(0, attacker.getTechnique() * 3
              - defender.getDefense() / 3);
    }
  }

  static class DamageStrategyFactory {
    public DamageStrategy createStrategy(String style) {
      if (style == null) {
        throw new IllegalArgumentException("Style must not be null");
      }

      switch (style.toLowerCase(Locale.ROOT)) {
        case "striking":
          return new StrikingStrategy();
        case "grappling":
          return new GrapplingStrategy();
        case "submission":
          return new SubmissionStrategy();
        default:
          throw new IllegalArgumentException(
                  "Unknown damage style: " + style);
      }
    }
  }

  // 3

  interface FightState {
    void tryTakedown(Fighter fighter);
    void tryStrike(Fighter fighter);
    void trySubmit(Fighter fighter);
  }

  static class StandingState implements FightState {
    @Override
    public void tryTakedown(Fighter fighter) {
      System.out.println("Боец проводит бросок из стойки.");
      fighter.setState(new GroundState());
    }

    @Override
    public void tryStrike(Fighter fighter) {
      System.out.println("Боец наносит удар из стойки.");
    }

    @Override
    public void trySubmit(Fighter fighter) {
      throw new IllegalStateException("Нельзя провести болевой из стойки");
    }
  }

  static class ClinchState implements FightState {
    @Override
    public void tryTakedown(Fighter fighter) {
      System.out.println("Боец проводит бросок из клинча.");
      fighter.setState(new GroundState());
    }

    @Override
    public void tryStrike(Fighter fighter) {
      System.out.println("Боец наносит удар в клинче.");
    }

    @Override
    public void trySubmit(Fighter fighter) {
      throw new IllegalStateException("Нельзя провести болевой из клинча");}
        }

static class GroundState implements FightState {
  @Override
  public void tryTakedown(Fighter fighter) {
    throw new IllegalStateException("Нельзя провести бросок, находясь на земле");
  }

  @Override
  public void tryStrike(Fighter fighter) {
    throw new IllegalStateException("В этой модели нельзя бить с земли");
  }

  @Override
  public void trySubmit(Fighter fighter) {
    System.out.println("Боец проводит болевой приём на земле.");

  }
}



static class Fighter {
  private final String name;
  private final int power;
  private final int technique;
  private final int defense;

  private DamageStrategy damageStrategy;
  private FightState fightState;

  public Fighter(String name, int power, int technique, int defense,
                 DamageStrategy damageStrategy) {
    this(name, power, technique, defense, damageStrategy,
            new StandingState());
  }

  public Fighter(String name, int power, int technique, int defense,
                 DamageStrategy damageStrategy, FightState initialState) {
    this.name = name;
    this.power = power;
    this.technique = technique;
    this.defense = defense;
    setDamageStrategy(damageStrategy);
    this.fightState = initialState;
  }

  public int calculateDamage(Fighter defender) {
    return damageStrategy.calculateDamage(this, defender);
  }

  public void setDamageStrategy(DamageStrategy damageStrategy) {
    if (damageStrategy == null) {
      throw new IllegalArgumentException("Strategy must not be null");
    }
    this.damageStrategy = damageStrategy;
  }

  private void setState(FightState newState) {
    if (newState == null) {
      throw new IllegalArgumentException("State must not be null");
    }
    this.fightState = newState;
  }

  public void tryTakedown() {
    fightState.tryTakedown(this);
  }

  public void tryStrike() {
    fightState.tryStrike(this);
  }

  public void trySubmit() {
    fightState.trySubmit(this);
  }

  public int getPower() {
    return power;
  }

  public int getTechnique() {
    return technique;
  }

  public int getDefense() {
    return defense;
  }

  public String getName() {
    return name;
  }
}






public static void main(String[] args) {
  DamageStrategyFactory factory = new DamageStrategyFactory();

  Fighter attacker = new Fighter(
          "Alex", 80, 70, 30,
          factory.createStrategy("striking"));

  Fighter defender = new Fighter(
          "Sam", 60, 50, 40,
          factory.createStrategy("grappling"));

  System.out.println("Задача 2. Расчёт урона:");
  System.out.println("Удар: "
          + attacker.calculateDamage(defender));


  attacker.setDamageStrategy(factory.createStrategy("grappling"));
  System.out.println("После смены стратегии на Grappling: "
          + attacker.calculateDamage(defender));

  attacker.setDamageStrategy(factory.createStrategy("submission"));
  System.out.println("После смены стратегии на Submission: "
          + attacker.calculateDamage(defender));

  System.out.println();
  System.out.println("Задача 3. Работа состояний:");

  Fighter fighter = new Fighter(
          "Fighter", 75, 65, 35,
          factory.createStrategy("striking"));

  fighter.tryStrike();       // Действие в стойке.
  fighter.tryTakedown();     // StandingState переводит на землю.
  fighter.trySubmit();       // Действие на земле.

  // Для демонстрации второго начального состояния создаём бойца в клинче.
  Fighter clinchFighter = new Fighter(
          "Clinch fighter", 75, 65, 35,
          factory.createStrategy("grappling"),
          new ClinchState());

  clinchFighter.tryStrike();
  clinchFighter.tryTakedown(); // ClinchState переводит на землю.
  clinchFighter.trySubmit();

  System.out.println();
  System.out.println("Все демонстрации завершены.");
}
}
