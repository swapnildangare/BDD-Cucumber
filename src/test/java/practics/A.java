package practics;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;

@TestMethodOrder(OrderAnnotation.class)
public class OrderedTests {

    @Test
    @Order(-2)
    public void test1() {
        System.out.println("Test 1");
    }
    
    @Test
    @Order(value = 0)
    public void test2() {
        System.out.println("Test 2");
    }

    @Test
    @Order(-1)
    public void test3() {
        System.out.println("Test 3");
    }
    @Test
    @Order(2)
    public void test4() {
        System.out.println("Test 4");
    }
}

