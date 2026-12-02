package com.bookstore.report;

import org.javamoney.moneta.Money;
import org.salespointframework.accountancy.Accountancy;
import org.salespointframework.accountancy.OrderPaymentEntry;
import org.salespointframework.core.Currencies;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

import javax.money.MonetaryAmount;

@Service
public class ReportService {

    private final Accountancy accountancy;

    public ReportService(Accountancy accountancy) {
        this.accountancy = accountancy;
    }

    public Streamable<OrderPaymentEntry> findPaymentEntries() {
        return accountancy.findAll(OrderPaymentEntry.class);
    }

    public MonetaryAmount getTotalRevenue() {
        return findPaymentEntries().stream()
                .map(OrderPaymentEntry::getValue)
                .reduce(Money.of(0, Currencies.EURO), MonetaryAmount::add);
    }
}