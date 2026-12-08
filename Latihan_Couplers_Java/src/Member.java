public record Member(String name, Contact contact) {
    public String email() {
        return contact.email();
    }
}
