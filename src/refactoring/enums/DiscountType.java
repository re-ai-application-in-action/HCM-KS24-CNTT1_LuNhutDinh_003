// =============================
// DiscountType.java
// =============================
public enum DiscountType {

    STUDENT,
    FESTIVAL;

    public static Optional<DiscountType> from(String value) {

        if (value == null || value.isBlank()) {
            return Optional.empty();
        }

        return Arrays.stream(values())
                .filter(type -> type.name().equalsIgnoreCase(value))
                .findFirst();
    }
}