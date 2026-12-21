# TP4 - Web Service SOAP (JAX-WS)

Ce TP contient un web service SOAP `EBank`, développé avec JAX-WS (`jaxws-rt` 4.0.2), et un client Java qui l'appelle.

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

## 1- Le serveur

`JaxWSServer` publie le service à l'adresse `http://localhost:8142/`.
Le WSDL se trouve à l'adresse `http://localhost:8142/?wsdl`.

Le service `EBank` propose trois opérations :

| Opération | Paramètre | Résultat |
|---|---|---|
| `ConvertEuroToDH` | `amount` (double) | le montant multiplié par 11.4 |
| `getAccount` | `id` (int) | un `BankAccount` dont le solde est tiré au hasard |
| `accountList` | aucun | une liste de 3 `BankAccount` |

## 2- Le client

Le plugin `jaxws-maven-plugin` lit le WSDL et génère les classes du package `proxy`.
`ClientWs` utilise ces classes pour appeler les trois opérations :

```java
EBankService middleware = new EBank().getEBankServicePort();
middleware.convertEuroToDH(6500);
middleware.getAccount(1);
middleware.accountList();
```

## 3- Test avec l'analyseur WSDL SOAP d'Oxygen

### ConvertEuroToDH

![Opération ConvertEuroToDH](Server-JaxWS/images/convertEuroto%20DH.png)

### getAccount

![Opération getAccount](Server-JaxWS/images/getAccount.png)

### accountList

![Opération accountList](Server-JaxWS/images/AccountList.png)
