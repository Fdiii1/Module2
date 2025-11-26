package Model;

import java.time.LocalDate;

public class Contact {
    private String phone;
    private String group;
    private String name;
    private String gender;
    private String address;
    private LocalDate birthday;
    private String email;

    public Contact(String phone, String group, String name, String gender,
                   String address, LocalDate birthday, String email) {
                this.phone = phone;
                this.group = group;
                this.name = name;
                this.gender = gender;
                this.address = address;
                this.birthday = birthday;
                this.email = email;

}
    public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
        public String getGroup() { return group; }
        public void setGroup(String group) { this.group = group; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getGender() { return gender; }
        public void setGender(String gender) { this.gender = gender; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public LocalDate getBirthday() { return birthday; }
        public void setBirthday(LocalDate birthday) { this.birthday = birthday; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        @Override
        public String toString() {
            return String.format("%-12s %-10s %-20s %-6s %-20s %-12s %-20s",
                    phone, group, name, gender, address,
                    birthday != null ? birthday.toString() : "", email);
        }

        public String toCSV() {
            return String.join(",", phone, group, name, gender, address,
                    birthday != null ? birthday.toString() : "", email);
        }

        public static Contact fromCSV(String line) {
            String[] parts = line.split(",");
            LocalDate bd = parts[5].isEmpty() ? null : LocalDate.parse(parts[5]);
            return new Contact(parts[0], parts[1], parts[2], parts[3],
                    parts[4], bd, parts[6]);
        }
    }

