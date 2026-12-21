# TP4 - Web Service SOAP (JAX-WS)


## Structure du projet

```
TP4
├── Server-JaxWS
│   ├── images
│   └── src/main/java
│       ├── server/JaxWSServer.java    → publie le web service
│       └── ws
│           ├── BankAccount.java       → classe d'un compte (accountId, balance, createdAt)
│           └── EBankService.java      → le web service EBank
└── Client-WS
    └── src/main/java
        ├── proxy/                     → classes générées depuis le WSDL (jaxws-maven-plugin)
        └── Client/ClientWs.java       → client qui appelle le web service
```

## - Test avec l'analyseur WSDL SOAP d'Oxygen

### ConvertEuroToDH

![Opération ConvertEuroToDH](Server-JaxWS/images/convertEuroto%20DH.png)

### getAccount

![Opération getAccount](Server-JaxWS/images/getAccount.png)

### accountList

![Opération accountList](Server-JaxWS/images/AccountList.png)
