package app.mapper.wallet;

import app.model.dto.wallet.WalletDto;
import app.model.entity.wallet.Wallet;

public class WalletMapper {
    public static WalletDto toWalletDto(Wallet wallet) {
        if (wallet == null) {
            return null;
        }

        return WalletDto.builder()
                .id(wallet.getId())
                .owner(wallet.getOwner())
                .status(wallet.getStatus())
                .updatedOn(wallet.getUpdatedOn())
                .createdOn(wallet.getCreatedOn())
                .currency(wallet.getCurrency())
                .balance(wallet.getBalance())
                .build();
    }
}
