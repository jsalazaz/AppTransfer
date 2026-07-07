package com.ensitech.transfer;

import static spark.Spark.*;

import com.google.gson.Gson;

public class TransferController {
    private static final Gson gson = new Gson();

    public static void init(AccountService service) {
        get("/accounts/:id", (req, res) -> {
            Account acc = service.getAccount(req.params(":id"));
            if (acc == null) { res.status(404); return "Not found"; }
            res.type("application/json");
            return gson.toJson(acc);
        });

        post("/transfer", (req, res) -> {
            TransferRequest tr = gson.fromJson(req.body(), TransferRequest.class);
            boolean ok = service.transfer(tr.fromId, tr.toId, tr.amount);
            res.type("application/json");
            return gson.toJson(ok ? "Transfer successful" : "Transfer failed");
        });
    }
}
