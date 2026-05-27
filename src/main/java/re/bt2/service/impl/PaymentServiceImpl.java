package re.bt2.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import re.bt2.dto.PaymentRequest;
import re.bt2.entity.Order;
import re.bt2.entity.UserAccount;
import re.bt2.repository.OrderRepository;
import re.bt2.repository.UserAccountRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final OrderRepository orderRepository;

    private final UserAccountRepository accountRepository;

    @Override
    @Transactional
    public String pay(PaymentRequest request) {

        try {

            log.info(
                    "Bắt đầu thanh toán: orderId={}, userId={}, amount={}",
                    request.getOrderId(),
                    request.getUserId(),
                    request.getAmount()
            );

            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {
                        log.warn(
                                "Không tìm thấy order: orderId={}",
                                request.getOrderId()
                        );

                        return new RuntimeException("Không tìm thấy order");
                    });

            if (!order.getUser().getId().equals(request.getUserId())) {

                log.warn(
                        "User không sở hữu order: userId={}, orderId={}",
                        request.getUserId(),
                        request.getOrderId()
                );

                throw new RuntimeException(
                        "Không được thanh toán order của người khác"
                );
            }

            if ("PAID".equals(order.getStatus())) {

                log.warn(
                        "Order đã được thanh toán trước đó: orderId={}",
                        order.getId()
                );

                throw new RuntimeException("Order đã PAID");
            }

            UserAccount account =
                    accountRepository.findByUserId(request.getUserId())
                            .orElseThrow(() -> {

                                log.warn(
                                        "Không tìm thấy tài khoản user: userId={}",
                                        request.getUserId()
                                );

                                return new RuntimeException(
                                        "Không tìm thấy tài khoản"
                                );
                            });

            if (account.getBalance() < request.getAmount()) {

                log.warn(
                        "Tài khoản không đủ tiền: balance={}, amount={}",
                        account.getBalance(),
                        request.getAmount()
                );

                throw new RuntimeException("Không đủ tiền");
            }

            // Giả lập lỗi DB
            if (request.getAmount() == 9999) {

                throw new RuntimeException("Đứt kết nối DB");
            }

            account.setBalance(
                    account.getBalance() - request.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);

            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công: orderId={}, số dư còn lại={}",
                    order.getId(),
                    account.getBalance()
            );

            return "Thanh toán thành công";

        } catch (Exception e) {

            log.error(
                    "Lỗi hệ thống khi thanh toán: {}",
                    e.getMessage(),
                    e
            );

            throw e;
        }
    }
}
