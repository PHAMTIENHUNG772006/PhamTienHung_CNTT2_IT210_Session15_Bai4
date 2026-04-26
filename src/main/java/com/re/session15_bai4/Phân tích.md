Phần 1 : phân tích


Phần A – Phân tích & Đề xuất
🎯 Input / Output

Input (từ Controller):

categoryName: String
discountPercentage: double

Output:

Số lượng sản phẩm được cập nhật
Hoặc thông báo lỗi:
% giảm giá không hợp lệ
Không tìm thấy sản phẩm


Giải pháp 1 – Load 50.000 bản ghi (KHÔNG nên)
List<Product> products = repo.findByCategoryNameAndStatus(categoryName, "ACTIVE");

for (Product p : products) {
double newPrice = p.getPrice() - (p.getPrice() * discount / 100);
p.setPrice(newPrice);
}

repo.saveAll(products);


Giải pháp 2 – Update trực tiếp DB (CHUẨN)
@Modifying
@Query("""
UPDATE Product p
SET p.price = p.price - (p.price * :discount / 100)
WHERE p.category.name = :categoryName
AND p.status = 'ACTIVE'
""")
int updatePriceByCategory(String categoryName, double discount);








