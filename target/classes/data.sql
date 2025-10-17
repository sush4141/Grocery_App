INSERT INTO product (id, name, description, price, quantity, image_url) VALUES
  (1, 'Apples',  'Fresh red apples',          120.00, 100, 'assets/img/apples.svg'),
  (2, 'Bananas', 'Ripe bananas',               60.00, 150, 'assets/img/bananas.svg'),
  (3, 'Milk 1L', 'Toned milk 1L pack',         55.00,  80, 'assets/img/milk.svg'),
  (4, 'Bread',   'Whole wheat bread',          45.00,  60, 'assets/img/bread.svg');

INSERT INTO delivery_slot (id, slot_date, start_time, end_time, capacity, booked) VALUES
  (1, CURRENT_DATE,     '10:00', '12:00', 10, 0),
  (2, CURRENT_DATE,     '12:00', '14:00', 10, 0),
  (3, CURRENT_DATE,     '16:00', '18:00', 10, 0),
  (4, CURRENT_DATE + 1, '10:00', '12:00', 10, 0);
