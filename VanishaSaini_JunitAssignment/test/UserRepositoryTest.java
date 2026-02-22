import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import java.util.Optional;

class UserRepositoryTest {

    private UserRepository repository = new UserRepository();

    // 1. Valid ID returns non-empty Optional
    @Test
    void testValidUserId() {

        Optional<User> user = repository.findById(1);

        assertTrue(user.isPresent());
    }

    // 2. Invalid ID returns empty Optional
    @Test
    void testInvalidUserId() {

        Optional<User> user = repository.findById(100);

        assertFalse(user.isPresent());
    }

    // 3. get() on empty Optional throws exception
    @Test
    void testGetOnEmptyOptional() {

        Optional<User> user = repository.findById(100);

        assertThrows(NoSuchElementException.class, () -> {
            user.get();
        });
    }

    // 4. orElse returns default user
    @Test
    void testOrElseDefaultUser() {

        User defaultUser = new User(0, "Default");

        User user = repository.findById(100)
                .orElse(defaultUser);

        assertEquals("Default", user.getName());
    }

    // 5. isPresent works correctly
    @Test
    void testIsPresent() {

        assertTrue(repository.findById(1).isPresent());
        assertFalse(repository.findById(200).isPresent());
    }
}