package com.ensitech.transfer;

public class Main {
    public static void main(String[] args) {
        AccountService service = new AccountService();
        TransferController.init(service);
        System.out.println("Money Transfer API running on http://localhost:4567");
    }
}
