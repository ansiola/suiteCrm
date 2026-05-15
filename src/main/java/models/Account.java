package models;

import java.util.Objects;

public class Account {
    private final String name;
    private final String phone;
    private final String website;
    private final String billingAddress;
    private final String shippingAddress;

    // Builder pattern для удобного создания
    private Account(Builder builder) {
        this.name = builder.name;
        this.phone = builder.phone;
        this.website = builder.website;
        this.billingAddress = builder.billingAddress;
        this.shippingAddress = builder.shippingAddress;
    }

    public static class Builder {
        private String name;
        private String phone;
        private String website;
        private String billingAddress;
        private String shippingAddress;

        public Builder withName(String name) {
            this.name = name;
            return this;
        }

        public Builder withPhone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder withWebsite(String website) {
            this.website = website;
            return this;
        }

        public Builder withBillingAddress(String billingAddress) {
            this.billingAddress = billingAddress;
            return this;
        }

        public Builder withShippingAddress(String shippingAddress) {
            this.shippingAddress = shippingAddress;
            return this;
        }

        public Account build() {
            return new Account(this);
        }
    }

    // Getters
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getWebsite() { return website; }
    public String getBillingAddress() { return billingAddress; }
    public String getShippingAddress() { return shippingAddress; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Objects.equals(name, account.name) &&
                Objects.equals(phone, account.phone) &&
                Objects.equals(website, account.website);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, phone, website);
    }

    @Override
    public String toString() {
        return "Account{name='" + name + "', phone='" + phone + "', website='" + website + "'}";
    }
}