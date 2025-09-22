import java.math.BigDecimal;

public class DomainPojo {
    private final String strCode;
    private final BigDecimal srValue;
    private final BigDecimal drValue;
    private final BigDecimal wrValue;

    public String getStrCode() {
        return strCode;
    }

    public BigDecimal getSrValue() {
        return srValue;
    }

    public BigDecimal getDrValue() {
        return drValue;
    }

    public BigDecimal getWrValue() {
        return wrValue;
    }
    public DomainPojo(String strCode, BigDecimal value) {
        this.strCode = strCode;
        this.srValue = value;
        this.drValue = value;
        this.wrValue = value;
    }

    public DomainPojo(String strCode, BigDecimal srValue, BigDecimal drValue, BigDecimal wrValue) {
        this.strCode = strCode;
        this.srValue = srValue;
        this.drValue = drValue;
        this.wrValue = wrValue;
    }
}
