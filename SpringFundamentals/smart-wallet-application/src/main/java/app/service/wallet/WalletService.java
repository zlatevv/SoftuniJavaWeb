package app.service.wallet;

import app.exception.wallet.WalletNotFoundException;
import app.model.entity.transaction.Transaction;
import app.model.entity.user.User;
import app.model.entity.wallet.Wallet;
import app.model.enums.transaction.TransactionStatus;
import app.model.enums.transaction.TransactionType;
import app.model.enums.wallet.WalletStatus;
import app.repository.wallet.WalletRepository;
import app.service.transaction.TransactionService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Currency;
import java.util.UUID;

@Service
public class WalletService {
    private final WalletRepository walletRepository;
    private final TransactionService transactionService;

    public WalletService(WalletRepository walletRepository, TransactionService transactionService) {
        this.walletRepository = walletRepository;
        this.transactionService = transactionService;
    }

    public Wallet createDefaultWallet(User user) {
        Wallet wallet = Wallet.builder()
                .owner(user)
                .createdOn(LocalDateTime.now())
                .status(WalletStatus.ACTIVE)
                .balance(BigDecimal.valueOf(20.00))
                .currency(Currency.getInstance("EUR"))
                .updatedOn(LocalDateTime.now())
                .build();
        walletRepository.save(wallet);

        return wallet;
    }

    @Transactional
    public Transaction topUp(UUID walletId, BigDecimal amount) {
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));

        String description = "Top Up Wallet with %.2f".formatted(amount);
        if (wallet.getStatus() == WalletStatus.INACTIVE) {
            return transactionService.createTransaction(
                    wallet.getOwner(),
                    "Some sender",
                    wallet.getId().toString(),
                    amount,
                    wallet.getBalance(),
                    wallet.getCurrency(),
                    TransactionType.DEPOSIT,
                    TransactionStatus.FAILED,
                    description,
                    "Wallet is inactive. Please contact support for more information."
            );
        }

        wallet.setBalance(wallet.getBalance().add(amount));
        wallet.setUpdatedOn(LocalDateTime.now());

        walletRepository.save(wallet);

        return transactionService.createTransaction(
                wallet.getOwner(),
                "Some sender",
                wallet.getId().toString(),
                amount,
                wallet.getBalance(),
                wallet.getCurrency(),
                TransactionType.DEPOSIT,
                TransactionStatus.SUCCEEDED,
                description,
                null
        );
    }

    @Transactional
    public Transaction charge(User user, UUID walletId, BigDecimal amount, String chargeDescription) {
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));

        if (wallet.getStatus() == WalletStatus.INACTIVE) {
            return transactionService.createTransaction(
                    wallet.getOwner(),
                    "Some sender",
                    wallet.getId().toString(),
                    amount,
                    wallet.getBalance(),
                    wallet.getCurrency(),
                    TransactionType.WITHDRAWAL,
                    TransactionStatus.FAILED,
                    chargeDescription,
                    "Wallet is inactive. Please contact support for more information."
            );
        }

        if (wallet.getBalance().compareTo(amount) < 0) {
            return transactionService.createTransaction(
                    wallet.getOwner(),
                    "Some sender",
                    wallet.getId().toString(),
                    amount,
                    wallet.getBalance(),
                    wallet.getCurrency(),
                    TransactionType.WITHDRAWAL,
                    TransactionStatus.FAILED,
                    chargeDescription,
                    "Insufficient funds."
            );
        }

        wallet.setBalance(wallet.getBalance().subtract(amount));
        wallet.setUpdatedOn(LocalDateTime.now());

        walletRepository.save(wallet);

        return transactionService.createTransaction(
                wallet.getOwner(),
                "Some sender",
                wallet.getId().toString(),
                amount,
                wallet.getBalance(),
                wallet.getCurrency(),
                TransactionType.WITHDRAWAL,
                TransactionStatus.SUCCEEDED,
                chargeDescription,
                null
        );
    }
}
