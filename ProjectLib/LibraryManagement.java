import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

/* ========== INTERFACE ========== */
interface IManageable {
    void displayInfo();
    String toFileString();
}

/* ========== ITEM & subclasses ========== */
abstract class Item implements IManageable {
    private String itemId;
    private String title;
    private String author;
    private int year;
    private boolean isBorrowed;

    public Item(String itemId, String title, String author, int year) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
        this.year = year;
        this.isBorrowed = false;
    }

    public String getItemId() { return itemId; }
    public String getTitle() { return title; }
    public void setTitle(String t) { title = t; }
    public String getAuthor() { return author; }
    public void setAuthor(String a) { author = a; }
    public int getYear() { return year; }
    public void setYear(int y) { year = y; }
    public boolean isBorrowed() { return isBorrowed; }
    public void setBorrowed(boolean b) { isBorrowed = b; }
    public abstract String getStatus();
    public abstract String getKind();
    public abstract void displayInfo();
    public abstract String toFileString();
    public abstract double calculateLateFee(int daysLate);
}

class Book extends Item {
    private int pages;

    public Book(String itemId, String title, String author, int year, int pages) {
        super(itemId, title, author, year);
        this.pages = pages;
    }

    public int getPages() { return pages; }
    public String getKind() { return "Book"; }
    @Override
    public void displayInfo() {
        String status = isBorrowed() ? "Đã mượn" : "Còn";
        System.out.println("\n" + "=".repeat(50));
        System.out.println("[SÁCH] ID: " + getItemId());
        System.out.println("Tên: " + getTitle());
        System.out.println("Tác giả: " + getAuthor());
        System.out.println("Năm xuất bản: " + getYear());
        System.out.println("Số trang: " + pages);
        System.out.println("Trạng thái: " + status);
        System.out.println("=".repeat(50));
    }
    public String getStatus()
    {
        if(isBorrowed())
            {
                String status = "Đã mượn";
                return status;
            }
        return "Còn";
    }
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 5000;
    }

    @Override
    public String toFileString() {
        return String.format("BOOK|%s|%s|%s|%d|%d|%b",
            getItemId(), getTitle(), getAuthor(), getYear(), pages, isBorrowed());
    }
}

class Magazine extends Item {
    private int issue;

    public Magazine(String itemId, String title, String author, int year, int issue) {
        super(itemId, title, author, year);
        this.issue = issue;
    }

    public int getIssue() { return issue; }
    public String getKind() { return "Magazine"; }
    @Override
    public void displayInfo() {
        String status = isBorrowed() ? "Đã mượn" : "Còn";
        System.out.println("\n" + "=".repeat(50));
        System.out.println("[TẠP CHÍ] ID: " + getItemId());
        System.out.println("Tên: " + getTitle());
        System.out.println("Tác giả: " + getAuthor());
        System.out.println("Năm xuất bản: " + getYear());
        System.out.println("Số phát hành: " + issue);
        System.out.println("Trạng thái: " + status);
        System.out.println("=".repeat(50));
    }
    public String getStatus()
    {
        if(isBorrowed())
            {
                String status = "Đã mượn";
                return status;
            }
        return "Còn";
    }
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 3000;
    }

    @Override
    public String toFileString() {
        return String.format("MAGAZINE|%s|%s|%s|%d|%d|%b",
            getItemId(), getTitle(), getAuthor(), getYear(), issue, isBorrowed());
    }
}

class DVD extends Item {
    private int duration;

    public DVD(String itemId, String title, String author, int year, int duration) {
        super(itemId, title, author, year);
        this.duration = duration;
    }

    public int getDuration() { return duration; }
    public String getKind() { return "DVD"; }
    @Override
    public void displayInfo() {
        String status = isBorrowed() ? "Đã mượn" : "Còn";
        System.out.println("\n" + "=".repeat(50));
        System.out.println("[DVD] ID: " + getItemId());
        System.out.println("Tên: " + getTitle());
        System.out.println("Đạo diễn: " + getAuthor());
        System.out.println("Năm xuất bản: " + getYear());
        System.out.println("Thời lượng: " + duration + " phút");
        System.out.println("Trạng thái: " + status);
        System.out.println("=".repeat(50));
    }
    public String getStatus()
    {
        if(isBorrowed())
            {
                String status = "Đã mượn";
                return status;
            }
        return "Còn";
    }
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 10000;
    }

    @Override
    public String toFileString() {
        return String.format("DVD|%s|%s|%s|%d|%d|%b",
            getItemId(), getTitle(), getAuthor(), getYear(), duration, isBorrowed());
    }
}

class Newspaper extends Item {
    private String publicationDate;

    public Newspaper(String itemId, String title, String author, int year, String publicationDate) {
        super(itemId, title, author, year);
        this.publicationDate = publicationDate;
    }

    public String getPublicationDate() { return publicationDate; }
    public String getKind() { return "Newspaper"; }
    @Override
    public void displayInfo() {
        String status = isBorrowed() ? "Đã mượn" : "Còn";
        System.out.println("\n" + "=".repeat(50));
        System.out.println("[BÁO] ID: " + getItemId());
        System.out.println("Tên: " + getTitle());
        System.out.println("Nhà xuất bản: " + getAuthor());
        System.out.println("Năm: " + getYear());
        System.out.println("Ngày phát hành: " + publicationDate);
        System.out.println("Trạng thái: " + status);
        System.out.println("=".repeat(50));
    }
    public String getStatus()
    {
        if(isBorrowed())
            {
                String status = "Đã mượn";
                return status;
            }
        return "Còn";
    }
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 2000;
    }

    @Override
    public String toFileString() {
        return String.format("NEWSPAPER|%s|%s|%s|%d|%s|%b",
            getItemId(), getTitle(), getAuthor(), getYear(), publicationDate, isBorrowed());
    }
}

class EBook extends Item {
    private double fileSize;
    private String format;

    public EBook(String itemId, String title, String author, int year, double fileSize, String format) {
        super(itemId, title, author, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    public double getFileSize() { return fileSize; }
    public String getFormat() { return format; }
    public String getKind() { return "EBook"; }
    @Override
    public void displayInfo() {
        String status = isBorrowed() ? "Đã mượn" : "Còn";
        System.out.println("\n" + "=".repeat(50));
        System.out.println("[SÁCH ĐIỆN TỬ] ID: " + getItemId());
        System.out.println("Tên: " + getTitle());
        System.out.println("Tác giả: " + getAuthor());
        System.out.println("Năm xuất bản: " + getYear());
        System.out.printf("Dung lượng: %.2f MB\n", fileSize);
        System.out.println("Định dạng: " + format);
        System.out.println("Trạng thái: " + status);
        System.out.println("=".repeat(50));
    }
    public String getStatus()
    {
        if(isBorrowed())
            {
                String status = "Đã mượn";
                return status;
            }
        return "Còn";
    }
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 3500;
    }

    @Override
    public String toFileString() {
        return String.format("EBOOK|%s|%s|%s|%d|%.2f|%s|%b",
            getItemId(), getTitle(), getAuthor(), getYear(), fileSize, format, isBorrowed());
    }
}

/* ========== USER, MEMBER, LIBRARIAN ========== */
class User implements IManageable {
    private String userId;
    private String name;
    private String email;
    private String phone;
    private String address;

    public User(String userId, String name, String email, String phone, String address) {
        this.userId = userId; this.name = name; this.email = email; this.phone = phone; this.address = address;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }

    public void setName(String n) { name = n; }
    public void setEmail(String e) { email = e; }
    public void setPhone(String p) { phone = p; }
    public void setAddress(String a) { address = a; }

    public void displayInfo() {
        System.out.println("UserID: " + userId + " | " + name + " | " + email + " | " + phone + " | " + address);
    }

    public String toFileString() {
        return String.join("|", Arrays.asList("USER", userId, name, email, phone, address));
    }

    public static User fromFileParts(String[] p) {
        if (p.length < 6) return null;
        return new User(p[1], p[2], p[3], p[4], p[5]);
    }
}

class Member extends User {
    private String membershipDate;
    private ArrayList<String> borrowedItemIds = new ArrayList<>();

    public Member(String userId, String name, String email, String phone, String address, String membershipDate) {
        super(userId, name, email, phone, address);
        this.membershipDate = membershipDate;
    }

    public String getMembershipDate() { return membershipDate; }
    public void addBorrowed(String id) { borrowedItemIds.add(id); }
    public void removeBorrowed(String id) { borrowedItemIds.remove(id); }
    public ArrayList<String> getBorrowedItemIds() { return borrowedItemIds; }

    @Override
    public void displayInfo() {
        System.out.println("MemberID: " + getUserId() + " | " + getName() + " | " + getEmail() + " | " + getPhone() + " | " + getAddress() + " | reg:" + membershipDate + " | borrowed:" + borrowedItemIds.size());
    }

    @Override
    public String toFileString() {
        String borrowed = String.join(",", borrowedItemIds);
        return String.join("|", Arrays.asList("MEMBER", getUserId(), getName(), getEmail(), getPhone(), getAddress(), membershipDate, borrowed));
    }

    public static Member fromFileParts(String[] p) {
        if (p.length < 7) return null;
        Member m = new Member(p[1], p[2], p[3], p[4], p[5], p[6]);
        if (p.length >= 8 && p[7] != null && !p[7].isEmpty()) {
            String[] b = p[7].split(",");
            for (String id : b) if (!id.trim().isEmpty()) m.addBorrowed(id.trim());
        }
        return m;
    }
}

class Librarian extends User {
    private String employeeId;
    private String password;

    public Librarian(String userId, String name, String email, String phone, String employeeId, String password) {
        super(userId, name, email, phone, "");
        this.employeeId = employeeId; this.password = password;
    }
    public String getEmployeeId() { return employeeId; }
    public boolean verifyLogin(String emp, String pwd) {
        return this.employeeId.equals(emp) && this.password.equals(pwd);
    }
    public String toFileString() {
        return 
            String.join("|", Arrays.asList("LIBRARIAN", getUserId(), getName(), getEmail(), getPhone(), employeeId, password));
    }
    public static Librarian fromParts(String[] p) {
        if (p.length < 7) return null;
        return new Librarian(p[1], p[2], p[3], p[4], p[5], p[6]);
    }
}

/* ========== INVOICE (kế thừa IManageable) ========== */
class Invoice implements IManageable {
    private String invoiceId;
    private String memberId;
    private ArrayList<String> itemIds;
    private Date borrowDate;
    private Date dueDate;
    private Date returnDate; // null nếu chưa trả
    private double lateFee;
    private double totalAmount;
    private String note;

    public static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public Invoice(String invoiceId, String memberId, ArrayList<String> itemIds, Date borrowDate, Date dueDate) {
        this.invoiceId = invoiceId;
        this.memberId = memberId;
        this.itemIds = new ArrayList<>(itemIds);
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.lateFee = 0.0;
        this.totalAmount = 0.0;
        this.note = "";
    }

    public String getInvoiceId() { return invoiceId; }
    public String getMemberId() { return memberId; }
    public ArrayList<String> getItemIds() { return itemIds; }
    public Date getBorrowDate() { return borrowDate; }
    public Date getDueDate() { return dueDate; }
    public Date getReturnDate() { return returnDate; }
    public double getLateFee() { return lateFee; }
    public double getTotalAmount() { return totalAmount; }
    public String getNote() { return note; }

    public void setReturn(Date d, double lateFee, double totalAmount, String note) {
        this.returnDate = d;
        this.lateFee = lateFee;
        this.totalAmount = totalAmount;
        this.note = note;
    }

    @Override
    public void displayInfo() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("Invoice ID: " + invoiceId);
        System.out.println("Member ID: " + memberId);
        System.out.println("Items: " + String.join(", ", itemIds));
        System.out.println("Borrow: " + (borrowDate==null ? "null" : sdf.format(borrowDate)));
        System.out.println("Due: " + (dueDate==null ? "null" : sdf.format(dueDate)));
        System.out.println("Return: " + (returnDate==null ? "Chưa trả" : sdf.format(returnDate)));
        System.out.println("Late fee: " + lateFee + " | Total: " + totalAmount);
        System.out.println("Note: " + note);
        System.out.println("-".repeat(50));
    }

    @Override
    public String toFileString() {
        String items = String.join(",", itemIds);
        String borrow = (borrowDate==null ? "null" : sdf.format(borrowDate));
        String due = (dueDate==null ? "null" : sdf.format(dueDate));
        String ret = (returnDate==null ? "null" : sdf.format(returnDate));
        return String.join("|", Arrays.asList("INVOICE", invoiceId, memberId, items, borrow, due, ret, String.valueOf(lateFee), String.valueOf(totalAmount), note));
    }

    public static Invoice fromFileString(String line) {
        try {
            String[] p = line.split("\\|", 10);
            if (!p[0].equals("INVOICE")) return null;
            String id = p[1];
            String mid = p[2];
            ArrayList<String> items = new ArrayList<>();
            if (!p[3].isEmpty()) {
                items.addAll(Arrays.asList(p[3].split(",")));
            }
            Date borrow = p[4].equals("null") ? null : sdf.parse(p[4]);
            Date due = p[5].equals("null") ? null : sdf.parse(p[5]);
            Invoice inv = new Invoice(id, mid, items, borrow, due);
            if (!p[6].equals("null")) inv.returnDate = sdf.parse(p[6]);
            inv.lateFee = Double.parseDouble(p[7]);
            inv.totalAmount = Double.parseDouble(p[8]);
            inv.note = p.length >= 10 ? p[9] : "";
            return inv;
        } catch (Exception e) {
            return null;
        }
    }
}

/* ========== LIBRARY  ========== */
class Library {
    private static ArrayList<Item> items = new ArrayList<>();

    public static void addItem(Item item) {
        items.add(item);
        System.out.println("✓ Đã thêm: " + item.getTitle());
    }

    public static boolean removeItem(String itemId) {
        Iterator<Item> it = items.iterator();
        while (it.hasNext()) {
            Item item = it.next();
            if (item.getItemId().equals(itemId)) {
                if (item.isBorrowed()) {
                    System.out.println("✗ Không thể xóa, tài liệu đang bị mượn!");
                    return false;
                }
                it.remove();
                System.out.println("✓ Đã xóa tài liệu ID: " + itemId);
                return true;
            }
        }
        System.out.println("✗ Không tìm thấy tài liệu ID: " + itemId);
        return false;
    }

    public static Item findItem(String itemId) {
        for (Item item : items) if (item.getItemId().equals(itemId)) return item;
        return null;
    }

    public static ArrayList<Item> searchByTitle(String title) {
        ArrayList<Item> results = new ArrayList<>();
        String titleLower = title.toLowerCase();
        for (Item item : items) if (item.getTitle().toLowerCase().contains(titleLower)) results.add(item);
        return results;
    }

    public static void displayAll() {
        if (items.isEmpty()) {
            System.out.println("\n⚠ Thư viện đang trống!");
            return;
        }
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DANH SÁCH TÀI LIỆU THƯ VIỆN (Tổng: " + items.size() + ")");
        System.out.println("=".repeat(60));
        System.out.println("==============================================================================================================================================");
          System.out.printf("|%-13s|%-14s|%-30s|%-19s|%-9s|%-19s|%-10s|\n",
                "Mã tài liệu", "Loại tài liệu", "Tên tài liệu", "Tác giả", "Năm", "Ngày phát hành", "Trạng thái");
        System.out.println("-------------------------------------------------------------------------------------------------------");

        // In từng dòng dữ liệu
        for (Item item:items) {
            System.out.printf("|%-13s|%-14s|%-30s|%-19s|%-9s|%-19s|%-10s|\n",
                    item.getItemId(), item.getKind(), item.getTitle(), item.getAuthor(), item.getYear(), item.getClass(), item.getStatus());
        }
    }

    public static boolean borrowItem(String itemId) {
        Item item = findItem(itemId);
        if (item != null) {
            if (!item.isBorrowed()) {
                item.setBorrowed(true);
                System.out.println("✓ Đã mượn: " + item.getTitle());
                return true;
            } else {
                System.out.println("✗ Tài liệu đã được mượn!");
                return false;
            }
        }
        System.out.println("✗ Không tìm thấy tài liệu ID: " + itemId);
        return false;
    }
    public static boolean returnItem(String itemId, int daysLate) {
        Item item = findItem(itemId);
        if (item != null) {
            if (item.isBorrowed()) {
                item.setBorrowed(false);
                double fee = daysLate > 0 ? item.calculateLateFee(daysLate) : 0;
                System.out.println("✓ Đã trả: " + item.getTitle());
                if (fee > 0) {
                    System.out.printf("⚠ Phí phạt trễ %d ngày: %.0fđ\n", daysLate, fee);
                }
                return true;
            } else {
                System.out.println("✗ Tài liệu chưa được mượn!");
                return false;
            }
        }
        System.out.println("✗ Không tìm thấy tài liệu ID: " + itemId);
        return false;
    }

    public static boolean saveToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Item item : items) writer.println(item.toFileString());
            System.out.println("✓ Đã lưu " + items.size() + " tài liệu vào " + filename);
            return true;
        } catch (IOException e) {
            System.out.println("✗ Lỗi khi lưu file: " + e.getMessage());
            return false;
        }
    }

    public static boolean loadFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            items.clear();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 2) continue;

                String type = parts[0];
                try {
                    switch (type) {
                        case "BOOK": {
                            // BOOK|id|title|author|year|pages|borrowed
                            Book b = new Book(parts[1], parts[2], parts[3], Integer.parseInt(parts[4]), Integer.parseInt(parts[5]));
                            b.setBorrowed(Boolean.parseBoolean(parts[6]));
                            items.add(b);
                            break;
                        }
                        case "MAGAZINE": {
                            Magazine m = new Magazine(parts[1], parts[2], parts[3], Integer.parseInt(parts[4]), Integer.parseInt(parts[5]));
                            m.setBorrowed(Boolean.parseBoolean(parts[6]));
                            items.add(m);
                            break;
                        }
                        case "DVD": {
                            DVD d = new DVD(parts[1], parts[2], parts[3], Integer.parseInt(parts[4]), Integer.parseInt(parts[5]));
                            d.setBorrowed(Boolean.parseBoolean(parts[6]));
                            items.add(d);
                            break;
                        }
                        case "NEWSPAPER": {
                            Newspaper n = new Newspaper(parts[1], parts[2], parts[3], Integer.parseInt(parts[4]), parts[5]);
                            n.setBorrowed(Boolean.parseBoolean(parts[6]));
                            items.add(n);
                            break;
                        }
                        case "EBOOK": {
                            // EBOOK|id|title|author|year|fileSize|format|borrowed
                            EBook e = new EBook(parts[1], parts[2], parts[3], Integer.parseInt(parts[4]), Double.parseDouble(parts[5]), parts[6]);
                            e.setBorrowed(Boolean.parseBoolean(parts[7]));
                            items.add(e);
                            break;
                        }
                        default:
                            break;
                    }
                } catch (Exception ex) {
                    // skip malformed line
                }
            }
            System.out.println("✓ Đã đọc " + items.size() + " tài liệu từ " + filename);
            return true;
        } catch (FileNotFoundException e) {
            System.out.println("⚠ File " + filename + " không tồn tại!");
            return false;
        } catch (IOException e) {
            System.out.println("✗ Lỗi khi đọc file: " + e.getMessage());
            return false;
        }
    }
}

/* ========== MAIN PROGRAM ========== */
public class LibraryManagement {
    private static Scanner scanner = new Scanner(System.in);

    // in-memory stores for members, librarians, invoices
    private static Map<String, Member> members = new LinkedHashMap<>();
    private static Map<String, Librarian> librarians = new LinkedHashMap<>();
    private static Map<String, Invoice> invoices = new LinkedHashMap<>();

    // files
    private static final String ITEMS_FILE = "library.txt";
    private static final String MEMBERS_FILE = "members.txt";
    private static final String LIBS_FILE = "librarians.txt";
    private static final String INVOICES_FILE = "invoices.txt";

    public static void main(String[] args) {
        // load data
        Library.loadFromFile(ITEMS_FILE);
        loadMembers();
        loadLibrarians();
        loadInvoices();
        // if no librarian exists, create default
        if (librarians.isEmpty()) {
            Librarian def = new Librarian("U000", "Admin", "admin@lib", "000", "LIB001", "12345");
            librarians.put(def.getEmployeeId(), def);
            System.out.println("Không có tài khoản thủ thư, tạo mặc định emp=LIB001 pw=12345");
            delay(1500, "Đang tạo mặc định");
        }

        // login screen
        clearScreen();
        System.out.println("===== ĐĂNG NHẬP THỦ THƯ =====");
        boolean logged = false;
        Librarian currentLib = null;
        int attempts = 0;
        while (!logged && attempts < 3) {
            System.out.print("Mã nhân viên: ");
            String emp = scanner.nextLine().trim();
            System.out.print("Mật khẩu: ");
            String pw = scanner.nextLine().trim();
            Librarian lib = librarians.get(emp);
            if (lib != null && lib.verifyLogin(emp, pw)) {
                delay(1500, "Đang đăng nhập");
                System.out.println("\nĐăng nhập thành công. Xin chào " + lib.getName() + "!");
                currentLib = lib;
                logged = true;
                break;
            } else {
                System.out.println("Sai mã hoặc mật khẩu. Thử lại.");
                attempts++;
            }
        }
        if (!logged) {
            System.out.println("Đăng nhập thất bại. Thoát.");
            return;
        }

        // enter main menu
        while (true) {
            clearScreen();
            displayMenu();
            System.out.print("\nNhập lựa chọn: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    manageItemMenu();
                    pause();
                    break;
                case "2":
                    manageMembersMenu();
                    break;
                case "3":
                    manageInvoicesMenu();
                    break;
                case "4":
                    clearScreen();
                    saveAll();
                    System.out.println("\n👋 Cảm ơn bạn đã sử dụng hệ thống!");
                    scanner.close();
                    return;
                default:
                    System.out.println("✗ Lựa chọn không hợp lệ!");
                    pause();
            }
        }
    }
    /* ========== Menus & helper functions ========== */
    public static void displayMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   HỆ THỐNG QUẢN LÝ THƯ VIỆN");
        System.out.println("=".repeat(60));
        System.out.println("1. Quản lý tài liệu (Items)");
        System.out.println("2. Quản lý thành viên (Users/Members)");
        System.out.println("3. Quản lý Hóa đơn (Invoices)");
        System.out.println("4. Thoát");
        System.out.println("=".repeat(60));
    }
    public static void manageItemMenu()
    {
        clearScreen();
        while (true) { 
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   HỆ THỐNG QUẢN LÝ TÀI LIỆU");
        System.out.println("=".repeat(60));
        System.out.println("1. Thêm tài liệu mới");
        System.out.println("2. Xóa tài liệu");
        System.out.println("3. Tìm kiếm tài liệu");
        System.out.println("4. Hiển thị tất cả tài liệu");
        System.out.println("5. Mượn tài liệu");
        System.out.println("6. Trả tài liệu");
        System.out.println("7. Lưu vào file");
        System.out.println("8. Đọc từ file");
        System.out.println("9. Thoát");
        System.out.println("=".repeat(60));
        String c = scanner.nextLine();
        switch (c) {
                case "1":
                    addItemMenu();
                    pause();
                    break;
                case "2":
                    clearScreen();
                    System.out.print("Nhập mã tài liệu cần xóa: ");
                    String removeId = scanner.nextLine();
                    Library.removeItem(removeId);
                    pause();
                    break;
                case "3":
                    searchMenu();
                    pause();
                    break;
                case "4":
                    clearScreen();
                    Library.displayAll();
                    pause();
                    break;
                case "5":
                    clearScreen();
                    System.out.print("Nhập mã tài liệu muốn mượn: ");
                    String borrowId = scanner.nextLine();
                    System.out.print("Nhập Member ID (người mượn): ");
                    String mid = scanner.nextLine();
                    Member mm = members.get(mid);
                    if (mm == null) {
                        System.out.println("Không tìm thấy member. Mời tạo member trước.");
                    } else {
                        if (Library.borrowItem(borrowId)) {
                            mm.addBorrowed(borrowId);
                            // create invoice for this borrow (simple): single item invoice
                            String invId = "INV" + String.format("%03d", invoices.size() + 1);
                            Date now = new Date();
                            Calendar cal = Calendar.getInstance();
                            cal.setTime(now);
                            cal.add(Calendar.DAY_OF_MONTH, 14); // due 14 days
                            ArrayList<String> list = new ArrayList<>(); list.add(borrowId);
                            Invoice inv = new Invoice(invId, mm.getUserId(), list, now, cal.getTime());
                            invoices.put(invId, inv);
                            System.out.println("Tạo hóa đơn: " + invId);
                        }
                    }
                    pause();
                    break;
                case "6":
                    clearScreen();
                    System.out.print("Nhập mã tài liệu muốn trả: ");
                    String returnId = scanner.nextLine();
                    System.out.print("Nhập Member ID: ");
                    String mid2 = scanner.nextLine();
                    System.out.print("Nhập số ngày trễ (0 nếu đúng hạn): ");
                    int daysLate = 0;
                    try { daysLate = Integer.parseInt(scanner.nextLine()); } catch (Exception e) { daysLate = 0; }
                    if (Library.returnItem(returnId, daysLate)) {
                        Member m2 = members.get(mid2);
                        if (m2 != null) m2.removeBorrowed(returnId);
                        // find invoice and set return info
                        for (Invoice inv : invoices.values()) {
                            if (inv.getMemberId().equals(mid2) && inv.getItemIds().contains(returnId) && inv.getReturnDate() == null) {
                                double fee = daysLate > 0 ? Library.findItem(returnId).calculateLateFee(daysLate) : 0;
                                double total = fee; // simple: total = fee (no price data)
                                inv.setReturn(new Date(), fee, total, "Trả bởi " + mid2);
                                System.out.println("Cập nhật hóa đơn " + inv.getInvoiceId());
                                break;
                            }
                        }
                    }
                    pause();
                    break;
                case "7":
                    clearScreen();
                    System.out.print("Nhập tên file (Enter để dùng library.txt): ");
                    String saveFile = scanner.nextLine(); if (saveFile.isEmpty()) saveFile = ITEMS_FILE;
                    Library.saveToFile(saveFile);
                    pause();
                    break;
                case "8":
                    clearScreen();
                    System.out.print("Nhập tên file (Enter để dùng library.txt): ");
                    String loadFile = scanner.nextLine(); if (loadFile.isEmpty()) loadFile = ITEMS_FILE;
                    Library.loadFromFile(loadFile);
                    pause();
                    break;
                case "9":
                    return;
                default:
                    System.out.print("Lựa chọn không hợp lệ");
                    pause();
        }
    }
    }
    public static void addItemMenu() {
        clearScreen();
        System.out.println("\n--- THÊM TÀI LIỆU MỚI ---");
        System.out.println("1. Thêm sách");
        System.out.println("2. Thêm tạp chí");
        System.out.println("3. Thêm DVD");
        System.out.println("4. Thêm báo");
        System.out.println("5. Thêm sách điện tử");
        System.out.print("Chọn loại tài liệu: ");
        String choice = scanner.nextLine();

        if (!choice.matches("[1-5]")) {
            System.out.println("✗ Lựa chọn không hợp lệ!");
            return;
        }

        System.out.print("Nhập mã tài liệu: ");
        String itemId = scanner.nextLine();
        System.out.print("Nhập tên: ");
        String title = scanner.nextLine();
        System.out.print("Nhập tác giả/đạo diễn/nhà xuất bản: ");
        String author = scanner.nextLine();
        System.out.print("Nhập năm xuất bản: ");
        int year = 0;
        try { year = Integer.parseInt(scanner.nextLine()); } catch (Exception e) { year = 0; }

        Item item = null;
        switch (choice) {
            case "1":
                System.out.print("Nhập số trang: ");
                int pages = Integer.parseInt(scanner.nextLine());
                item = new Book(itemId, title, author, year, pages);
                break;
            case "2":
                System.out.print("Nhập số phát hành: ");
                int issue = Integer.parseInt(scanner.nextLine());
                item = new Magazine(itemId, title, author, year, issue);
                break;
            case "3":
                System.out.print("Nhập thời lượng (phút): ");
                int duration = Integer.parseInt(scanner.nextLine());
                item = new DVD(itemId, title, author, year, duration);
                break;
            case "4":
                System.out.print("Nhập ngày phát hành (dd/MM/yyyy): ");
                String pubDate = scanner.nextLine();
                item = new Newspaper(itemId, title, author, year, pubDate);
                break;
            case "5":
                System.out.print("Nhập dung lượng file (MB): ");
                double fileSize = Double.parseDouble(scanner.nextLine());
                System.out.print("Nhập định dạng (PDF/EPUB/MOBI): ");
                String format = scanner.nextLine();
                item = new EBook(itemId, title, author, year, fileSize, format);
                break;
        }

        if (item != null) Library.addItem(item);
    }

    public static void searchMenu() {
        clearScreen();
        System.out.println("\n--- TÌM KIẾM TÀI LIỆU ---");
        System.out.println("1. Tìm theo mã");
        System.out.println("2. Tìm theo tên");
        System.out.print("Chọn phương thức tìm kiếm: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            System.out.print("Nhập mã tài liệu: ");
            String itemId = scanner.nextLine();
            Item item = Library.findItem(itemId);
            if (item != null) item.displayInfo();
            else System.out.println("✗ Không tìm thấy tài liệu!");
        } else if (choice.equals("2")) {
            System.out.print("Nhập từ khóa tìm kiếm: ");
            String title = scanner.nextLine();
            ArrayList<Item> results = Library.searchByTitle(title);
            if (!results.isEmpty()) {
                System.out.println("\n✓ Tìm thấy " + results.size() + " kết quả:");
                for (Item item : results) item.displayInfo();
            } else {
                System.out.println("✗ Không tìm thấy kết quả nào!");
            }
        } else {
            System.out.println("✗ Lựa chọn không hợp lệ!");
        }
    }

    /* ========== MEMBERS management ========== */
    public static void manageMembersMenu() {
        while (true) {
            clearScreen();
            System.out.println("\n--- QUẢN LÝ THÀNH VIÊN ---");
            System.out.println("1. Thêm thành viên");
            System.out.println("2. Xóa thành viên");
            System.out.println("3. Tìm thành viên");
            System.out.println("4. Liệt kê tất cả");
            System.out.println("5. Quay lại");
            System.out.print("Chọn: ");
            String c = scanner.nextLine();
            switch (c) {
                case "1": addMember(); pause(); break;
                case "2": deleteMember(); pause(); break;
                case "3": findMember(); pause(); break;
                case "4": listAllMembers(); pause(); break;
                case "5": return;
                default: System.out.println("Không hợp lệ."); pause();
            }
        }
    }

    private static void addMember() {
        System.out.print("Member ID: "); String id = scanner.nextLine().trim();
        if (members.containsKey(id)) { System.out.println("ID đã tồn tại."); return; }
        System.out.print("Name: "); String name = scanner.nextLine().trim();
        System.out.print("Email: "); String email = scanner.nextLine().trim();
        System.out.print("Phone: "); String phone = scanner.nextLine().trim();
        System.out.print("Address: "); String address = scanner.nextLine().trim();
        System.out.print("Membership date (yyyy-mm-dd): "); String md = scanner.nextLine().trim();
        Member m = new Member(id, name, email, phone, address, md);
        members.put(id, m);
        System.out.println("Đã thêm thành viên " + id);
    }

    private static void deleteMember() {
        System.out.print("Member ID cần xóa: "); String id = scanner.nextLine().trim();
        Member m = members.get(id);
        if (m == null) { System.out.println("Không tìm thấy."); return; }
        if (!m.getBorrowedItemIds().isEmpty()) { System.out.println("Không thể xóa: thành viên đang mượn tài liệu."); return; }
        members.remove(id);
        System.out.println("Đã xóa thành viên " + id);
    }

    private static void findMember() {
        System.out.print("Member ID: "); String id = scanner.nextLine().trim();
        Member m = members.get(id);
        if (m == null) System.out.println("Không tìm thấy."); else m.displayInfo();
    }

    private static void listAllMembers() {
        if (members.isEmpty()) { System.out.println("Chưa có thành viên."); return; }
         System.out.println("==============================================================================================================================================");
          System.out.printf("|%-15s|%-21s|%-33s|%-19s|%-15s|%-19s|%-10s|\n",
                "Mã người dùng", "Tên người dùng", "Email", "Số điện thoại", "Địa chỉ", "Ngày đăng ký"," Số tài liệu mượn");
        System.out.println("-------------------------------------------------------------------------------------------------------");
        for (Member m : members.values())
        {
            System.out.printf("|%-15s|%-21s|%-33s|%-19s|%-15s|%-19s|%-10d|\n",
                    m.getUserId(), m.getName(), m.getEmail(), m.getPhone(), m.getAddress(), m.getMembershipDate(), m.getBorrowedItemIds().size());
        }
    }

    /* ========== INVOICE management ========== */
    private static void manageInvoicesMenu() {
        while (true) {
            clearScreen();
            System.out.println("\n--- HÓA ĐƠN ---");
            System.out.println("1. Liệt kê toàn bộ hóa đơn");
            System.out.println("2. Xem hóa đơn theo ID");
            System.out.println("3. Tạo hóa đơn thủ công");
            System.out.println("4. Xóa hóa đơn");
            System.out.println("5. Quay lại");
            System.out.print("Chọn: ");
            String c = scanner.nextLine();
            switch (c) {
                case "1": listAllInvoices(); pause(); break;
                case "2": viewInvoiceById(); pause(); break;
                case "3": createInvoiceManual(); pause(); break;
                case "4": deleteInvoice(); pause(); break;
                case "5": return;
                default: System.out.println("Không hợp lệ."); pause();
            }
        }
    }

    private static void listAllInvoices() {
        if (invoices.isEmpty()) { System.out.println("Chưa có hóa đơn."); return; }
         System.out.println("DANH SÁCH HÓA ĐƠN THƯ VIỆN (Tổng: " + invoices.size() + ")");
        System.out.println("=".repeat(60));
        System.out.println("==============================================================================================================================================");
          System.out.printf("|%-13s|%-14s|%-30s|%-19s|%-9s|%-19s|%-10s|%-10s|\n",
                "Mã hóa đơn", "Mã người dùng", "Mã sách", " Ngày mượn", "Hạn mượn", "Ngày trả", "Số ngày trễ hạn", "Tổng phí");
        System.out.println("-------------------------------------------------------------------------------------------------------");

        for (Invoice inv : invoices.values())
        {
            System.out.printf("|%-13s|%-14s|%-30s|%-19s|%-9s|%-19s|%-10.0f|%-10.0f|\n",
                    inv.getInvoiceId(), inv.getMemberId(), String.join(",", inv.getItemIds()),
                    (inv.getBorrowDate()==null ? "null" : Invoice.sdf.format(inv.getBorrowDate())),
                    (inv.getDueDate()==null ? "null" : Invoice.sdf.format(inv.getDueDate())),
                    (inv.getReturnDate()==null ? "Chưa trả" : Invoice.sdf.format(inv.getReturnDate())),
                    inv.getLateFee(), inv.getTotalAmount());
        }
    }

    private static void viewInvoiceById() {
        System.out.print("Invoice ID: "); String id = scanner.nextLine().trim();
        Invoice inv = invoices.get(id);
        if (inv == null) System.out.println("Không tìm thấy."); else inv.displayInfo();
    }

    private static void createInvoiceManual() {
        System.out.print("Invoice ID: "); String iid = scanner.nextLine().trim();
        System.out.print("Member ID: "); String mid = scanner.nextLine().trim();
        Member m = members.get(mid);
        if (m == null) { System.out.println("Member không tồn tại."); return; }
        System.out.print("Danh sách Item IDs (phân tách bằng dấu phẩy): "); String line = scanner.nextLine();
        ArrayList<String> itemIds = new ArrayList<>();
        for (String s : line.split(",")) if (!s.trim().isEmpty()) itemIds.add(s.trim());
        Date now = new Date();
        Calendar cal = Calendar.getInstance(); cal.setTime(now); cal.add(Calendar.DAY_OF_MONTH, 14);
        Invoice inv = new Invoice(iid, mid, itemIds, now, cal.getTime());
        invoices.put(iid, inv);
        // mark items borrowed and add to member
        for (String id : itemIds) {
            Item it = Library.findItem(id);
            if (it != null && !it.isBorrowed()) {
                it.setBorrowed(true);
                m.addBorrowed(id);
            }
        }
        System.out.println("Đã tạo hóa đơn " + iid);
    }

    private static void deleteInvoice() {
        System.out.print("Invoice ID cần xóa: "); String id = scanner.nextLine().trim();
        if (invoices.containsKey(id)) {
            invoices.remove(id); System.out.println("Đã xóa hóa đơn " + id);
        } else System.out.println("Không tìm thấy hóa đơn.");
    }

    /* ========== Save / Load for members, librarians, invoices ========== */
    private static void saveAll() {
        Library.saveToFile(ITEMS_FILE);
        saveMembers();
        saveLibrarians();
        saveInvoices();
        System.out.println("Đã lưu toàn bộ dữ liệu.");
    }

    private static void loadMembers() {
        File f = new File(MEMBERS_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            members.clear();
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|", 9);
                if (p.length == 0) continue;
                if (p[0].equals("MEMBER")) {
                    Member m = Member.fromFileParts(p);
                    if (m != null) members.put(m.getUserId(), m);
                }
            }
            System.out.println("Đã load members: " + members.size());
        } catch (Exception e) {
            System.out.println("Lỗi load members: " + e.getMessage());
        }
    }

    private static void saveMembers() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(MEMBERS_FILE))) {
            for (Member m : members.values()) pw.println(m.toFileString());
            System.out.println("Đã lưu members: " + members.size());
        } catch (Exception e) {
            System.out.println("Lỗi save members: " + e.getMessage());
        }
    }

    private static void loadLibrarians() {
        File f = new File(LIBS_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            librarians.clear();
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|", 8);
                if (p.length == 0) continue;
                if (p[0].equals("LIBRARIAN")) {
                    Librarian lib = Librarian.fromParts(p);
                    if (lib != null) librarians.put(lib.getEmployeeId(), lib);
                }
            }
            System.out.println("Đã load librarians: " + librarians.size());
        } catch (Exception e) {
            System.out.println("Lỗi load librarians: " + e.getMessage());
        }
    }

    private static void saveLibrarians() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(LIBS_FILE))) {
            for (Librarian lib : librarians.values()) pw.println(lib.toFileString());
            System.out.println("Đã lưu librarians: " + librarians.size());
        } catch (Exception e) {
            System.out.println("Lỗi save librarians: " + e.getMessage());
        }
    }

    private static void loadInvoices() {
        File f = new File(INVOICES_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            invoices.clear();
            while ((line = br.readLine()) != null) {
                Invoice inv = Invoice.fromFileString(line);
                if (inv != null) invoices.put(inv.getInvoiceId(), inv);
            }
            System.out.println("Đã load invoices: " + invoices.size());
        } catch (Exception e) {
            System.out.println("Lỗi load invoices: " + e.getMessage());
        }
    }

    private static void saveInvoices() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(INVOICES_FILE))) {
            for (Invoice inv : invoices.values()) pw.println(inv.toFileString());
            System.out.println("Đã lưu invoices: " + invoices.size());
        } catch (Exception e) {
            System.out.println("Lỗi save invoices: " + e.getMessage());
        }
    }

    /* ========== Utility: clearScreen, delay, pause ========== */
    public static void clearScreen() {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            if (os.contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.println("\n" + "-".repeat(30) + "\n");
        }
    }

    // ms = 1500 for 1.5s, message optional
    public static void delay(long ms, String message) {
        try {
            if (message != null && !message.isEmpty()) System.out.print(message);
            int steps = 3;
            long step = Math.max(1, ms / steps);
            for (int i = 0; i < steps; i++) {
                Thread.sleep(step);
                System.out.print(".");
            }
            System.out.println();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void pause() {
        System.out.print("\nNhấn Enter để tiếp tục...");
        scanner.nextLine();
    }
}
