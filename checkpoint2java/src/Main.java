
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Main {


    @Target(ElementType.FIELD)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface NotNull {
    }


    @Target(ElementType.FIELD)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Length {
        int max();
    }

    @Target(ElementType.FIELD)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Range {
        int min();
        int max();
    }

static class User {

    @NotNull
    private String name;

    @Length(max = 10)
    private String nickname;

    @Range(min = 18, max = 100)
    private int age;

    @Range(min = 1, max = 5)
    private Integer rating;

    public User(String name, String nickname, int age, Integer rating) {
        this.name = name;
        this.nickname = nickname;
        this.age = age;
        this.rating = rating;
    }
}

static class Validator {

    public static List<String> validate(Object obj) {
        List<String> errors = new ArrayList<>();

        if (obj == null) {
            errors.add("Object must not be null");
            return errors;
        }

        Field[] fields = obj.getClass().getDeclaredFields();

        for (Field field : fields) {
            try {
                field.setAccessible(true);
                Object value = field.get(obj);

                if (field.isAnnotationPresent(NotNull.class) && value == null) {
                    errors.add("Field " + field.getName() + " must not be null");
                }

                Length length = field.getAnnotation(Length.class);
                if (length != null && value instanceof String text) {
                    if (text.length() > length.max()) {
                        errors.add("Field " + field.getName()
                                + " length exceeds max value");
                    }
                }

                Range range = field.getAnnotation(Range.class);
                if (range != null && value instanceof Number number) {
                    double numberValue = number.doubleValue();

                    if (Double.isNaN(numberValue)
                            || numberValue < range.min()
                            || numberValue > range.max()) {
                        errors.add("Field " + field.getName()
                                + " must be between " + range.min()
                                + " and " + range.max());
                    }
                }
            } catch (IllegalAccessException | RuntimeException e) {
                // Если поле недоступно, продолжаем проверять остальные поля.
            }
        }

        return errors;
    }
}

public static void main(String[] args) {
    User user = new User(
            null,
            "VeryLongNickname",
            15,
            7
    );

    List<String> errors = Validator.validate(user);

    if (errors.isEmpty()) {
        System.out.println("Ошибок нет");
    } else {
        for (String error : errors) {
            System.out.println(error);
        }
    }
}
}