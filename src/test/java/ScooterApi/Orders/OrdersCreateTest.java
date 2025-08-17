package ScooterApi.Orders;

import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.DisplayName;
import java.util.List;

public class OrdersCreateTest {
    private OrdersClient client = new OrdersClient();
    private OrderData order;

    @ParameterizedTest
    @MethodSource("ScooterApi.Orders.OrderData#orderColorsProvider")
    @DisplayName("Создание заказа с разными цветами")
    @Description("Проверяем создание заказа с разными комбинациями цветов")
    public void createOrderWithDifferentColors(List<String> colors) {
        order = OrderData.createBaseOrder();
        if (colors != null) {
            order.setColor(colors);
        }

        Response response = client.createOrder(order);

        assertThat("Статус ответа должен быть 201",
                response.statusCode(),
                equalTo(201));

        assertThat("Ответ должен содержать track",
                response.jsonPath().get("track"),
                notNullValue());
    }
}