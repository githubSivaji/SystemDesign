import model.Merchant;

import java.util.HashMap;
import java.util.Map;

public class MerchantRepository {

    private Map<String, Merchant> merchants = new HashMap<>();

    public void save(Merchant merchant) {
        merchants.put(merchant.getMerchantId(), merchant);
    }

    public Merchant findById(String merchantId) {
        return merchants.get(merchantId);
    }
}