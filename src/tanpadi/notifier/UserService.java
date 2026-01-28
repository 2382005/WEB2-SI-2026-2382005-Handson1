package tanpadi.notifier;

// UserService class (tanpa DI)
class UserService {
    public void registerUser(String name) {
        System.out.println("User registered: " + name);

        // Hardcoded: kirim email
        System.out.println("Sending email to " + name);
    }
}
