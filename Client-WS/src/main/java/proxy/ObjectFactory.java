
package proxy;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the proxy package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _ConvertEuroToDH_QNAME = new QName("http://ws/", "ConvertEuroToDH");
    private static final QName _ConvertEuroToDHResponse_QNAME = new QName("http://ws/", "ConvertEuroToDHResponse");
    private static final QName _AccountList_QNAME = new QName("http://ws/", "accountList");
    private static final QName _AccountListResponse_QNAME = new QName("http://ws/", "accountListResponse");
    private static final QName _GetAccount_QNAME = new QName("http://ws/", "getAccount");
    private static final QName _GetAccountResponse_QNAME = new QName("http://ws/", "getAccountResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: proxy
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ConvertEuroToDH }
     * 
     * @return
     *     the new instance of {@link ConvertEuroToDH }
     */
    public ConvertEuroToDH createConvertEuroToDH() {
        return new ConvertEuroToDH();
    }

    /**
     * Create an instance of {@link ConvertEuroToDHResponse }
     * 
     * @return
     *     the new instance of {@link ConvertEuroToDHResponse }
     */
    public ConvertEuroToDHResponse createConvertEuroToDHResponse() {
        return new ConvertEuroToDHResponse();
    }

    /**
     * Create an instance of {@link AccountList }
     * 
     * @return
     *     the new instance of {@link AccountList }
     */
    public AccountList createAccountList() {
        return new AccountList();
    }

    /**
     * Create an instance of {@link AccountListResponse }
     * 
     * @return
     *     the new instance of {@link AccountListResponse }
     */
    public AccountListResponse createAccountListResponse() {
        return new AccountListResponse();
    }

    /**
     * Create an instance of {@link GetAccount }
     * 
     * @return
     *     the new instance of {@link GetAccount }
     */
    public GetAccount createGetAccount() {
        return new GetAccount();
    }

    /**
     * Create an instance of {@link GetAccountResponse }
     * 
     * @return
     *     the new instance of {@link GetAccountResponse }
     */
    public GetAccountResponse createGetAccountResponse() {
        return new GetAccountResponse();
    }

    /**
     * Create an instance of {@link BankAccount }
     * 
     * @return
     *     the new instance of {@link BankAccount }
     */
    public BankAccount createBankAccount() {
        return new BankAccount();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDH }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDH }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "ConvertEuroToDH")
    public JAXBElement<ConvertEuroToDH> createConvertEuroToDH(ConvertEuroToDH value) {
        return new JAXBElement<>(_ConvertEuroToDH_QNAME, ConvertEuroToDH.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDHResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDHResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "ConvertEuroToDHResponse")
    public JAXBElement<ConvertEuroToDHResponse> createConvertEuroToDHResponse(ConvertEuroToDHResponse value) {
        return new JAXBElement<>(_ConvertEuroToDHResponse_QNAME, ConvertEuroToDHResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AccountList }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AccountList }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "accountList")
    public JAXBElement<AccountList> createAccountList(AccountList value) {
        return new JAXBElement<>(_AccountList_QNAME, AccountList.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AccountListResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AccountListResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "accountListResponse")
    public JAXBElement<AccountListResponse> createAccountListResponse(AccountListResponse value) {
        return new JAXBElement<>(_AccountListResponse_QNAME, AccountListResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAccount }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAccount }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "getAccount")
    public JAXBElement<GetAccount> createGetAccount(GetAccount value) {
        return new JAXBElement<>(_GetAccount_QNAME, GetAccount.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAccountResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAccountResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "getAccountResponse")
    public JAXBElement<GetAccountResponse> createGetAccountResponse(GetAccountResponse value) {
        return new JAXBElement<>(_GetAccountResponse_QNAME, GetAccountResponse.class, null, value);
    }

}
