package com.ibank.IBankService.mapper;

import com.ibank.IBankService.dto.AccountDto;
import com.ibank.IBankService.entity.Account;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;

public class AccountsMapper {
    public static AccountDto mapsToAccountDto(Account account){
        if(Objects.isNull(account)){
            return null;
        }
        AccountDto accountDto = new AccountDto();
        accountDto.setCustomerId(account.getCustomerId());
        accountDto.setAccountNumber(account.getAccountNumber());
        accountDto.setAccountType(account.getAccountType());
        accountDto.setBranchAddress(account.getBranchAddress());
        return accountDto;
    }

    public static void mapsToAccount(AccountDto accountDto, Account account) {
        if (accountDto == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "AccountDto is null");
        }

        if (accountDto.getCustomerId() != null)
            account.setCustomerId(accountDto.getCustomerId());

        if (accountDto.getAccountNumber() != null)
            account.setAccountNumber(accountDto.getAccountNumber());

        if (accountDto.getAccountType() != null)
            account.setAccountType(accountDto.getAccountType());

        if (accountDto.getBranchAddress() != null)
            account.setBranchAddress(accountDto.getBranchAddress());
    }

}
