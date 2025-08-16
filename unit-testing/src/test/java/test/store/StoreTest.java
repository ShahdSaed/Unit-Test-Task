package test.store;

import com.mycompany.unit.testing.account.*;
import com.mycompany.unit.testing.store.*;
import org.junit.jupiter.api.*;

public class StoreTest {

    @Test
    void buy_shouldReduceQuantity_whenProductIsAvailableAndPaymentSuccess() {
        // Arrange
        AccountManager accountManager = new AccountManagerSuccessStub();
        Store store = new StoreImpl(accountManager);
        Product product = new Product();
        product.setQuantity(4);
        product.setPrice(100);
        Customer customer = new Customer();

        // Act
        store.buy(product, customer);

        // Assert
        Assertions.assertEquals(3, product.getQuantity());
    }

    @Test
    void buy_shouldThrowException_whenProductOutOfStock() {
        // Arrange
        AccountManager accountManager = new AccountManagerSuccessStub();
        Store store = new StoreImpl(accountManager);
        Product product = new Product();
        product.setQuantity(0);
        product.setPrice(100);
        Customer customer = new Customer();

        // Act
        RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> {
            store.buy(product, customer);
        });

        // Assert
        Assertions.assertEquals("Product out of stock", exception.getMessage());
    }

    @Test
    void buy_shouldThrowException_whenWithdrawFails() {
        // Arrange
        AccountManager accountManager = new AccountManagerFailStub();
        Store store = new StoreImpl(accountManager);
        Product product = new Product();
        product.setQuantity(1);
        product.setPrice(80);
        Customer customer = new Customer();

        // Act
        RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> {
            store.buy(product, customer);
        });
        
        // Assert
        Assertions.assertEquals("Payment failure: fail", exception.getMessage());
        Assertions.assertEquals(1, product.getQuantity());
    }

    static class AccountManagerSuccessStub implements AccountManager {
        @Override
        public void deposit(Customer customer, int amount) {
        }

        @Override
        public String withdraw(Customer customer, int amount) {
            return "success";
        }
    }

    static class AccountManagerFailStub implements AccountManager {
        @Override
        public void deposit(Customer customer, int amount) {
        }

        @Override
        public String withdraw(Customer customer, int amount) {
            return "fail";
        }
    }
}
