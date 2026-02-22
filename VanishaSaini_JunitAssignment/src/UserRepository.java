import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {

    private List<User> users = new ArrayList<>();

    // constructor – adding sample users
    public UserRepository() {
        users.add(new User(1, "Ritesh"));
        users.add(new User(2, "Aman"));
    }

    public Optional<User> findById(int id) {

        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst();   // returns Optional<User>
    }
}