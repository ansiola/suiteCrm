package models;

import java.util.Objects;

public class Account {
    private final String name;
    private final String phone;
    private final String website;

    private Account(Builder builder) {
        this.name = builder.name;
        this.phone = builder.phone;
        this.website = builder.website;
    }

    public static class Builder {
        private String name;
        private String phone;
        private String website;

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

        public Account build() {
            return new Account(this);
        }
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getWebsite() { return website; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Objects.equals(name, account.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Account{name='" + name + "'}";
    }
}