package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {
    // Khởi tạo đối tượng Logger để ghi nhật ký cho class App
    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        logger.info("Starting Application...");

        int result = add(5, 10);

        // Sử dụng dấu {} làm placeholder để chèn giá trị biến vào log
        logger.info("Result is: {}", result);
    }

    // Một hàm cộng đơn giản để chúng ta có thể viết unit test ở bước sau
    public static int add(int a, int b) {
        return a + b;
    }
}