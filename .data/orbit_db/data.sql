drop database orbit_db;
create database orbit_db;
use orbit_db;

-- 회원 데이터
INSERT INTO `user`
  (`name`, `password`, `profile_name`, `profile_email`, `profile_phone_number`, `profile_picture_image`, `role_type`, `state_type`, `create_date_time`, `update_date_time`)
VALUES
  ('user1', '{bcrypt}$2a$10$N5eR.mByFEd11sCGBzXGWuJ4hh2llIc4PIXh9HGSF3108RSOD5bjC', '회원1', 'sjhx777@gmail.com', '+82 10-0000-0001', NULL, 'MASTER', 'SIGN_UP', NOW(), NOW()),
  ('user2', '{bcrypt}$2a$10$N5eR.mByFEd11sCGBzXGWuJ4hh2llIc4PIXh9HGSF3108RSOD5bjC', '회원2', 'sjhx77.7@gmail.com', '+82 10-0000-0002', NULL, 'MEMBER', 'SIGN_UP', NOW(), NOW()),
  ('user3', '{bcrypt}$2a$10$N5eR.mByFEd11sCGBzXGWuJ4hh2llIc4PIXh9HGSF3108RSOD5bjC', '회원3', 'sjhx7.77@gmail.com', '+82 10-0000-0003', NULL, 'MEMBER', 'SIGN_UP', NOW(), NOW()),
  ('user4', '{bcrypt}$2a$10$N5eR.mByFEd11sCGBzXGWuJ4hh2llIc4PIXh9HGSF3108RSOD5bjC', '회원4', 'sjhx7.7.7@gmail.com', '+82 10-0000-0004', NULL, 'MEMBER', 'SIGN_UP', NOW(), NOW()),
  ('user5', '{bcrypt}$2a$10$N5eR.mByFEd11sCGBzXGWuJ4hh2llIc4PIXh9HGSF3108RSOD5bjC', '회원5', 'sjhx.777@gmail.com', '+82 10-0000-0005', NULL, 'MEMBER', 'SIGN_UP', NOW(), NOW()),
  ('user6', '{bcrypt}$2a$10$N5eR.mByFEd11sCGBzXGWuJ4hh2llIc4PIXh9HGSF3108RSOD5bjC', '회원6', 'sjhx.77.7@gmail.com', '+82 10-0000-0006', NULL, 'MEMBER', 'SIGN_UP', NOW(), NOW()),
  ('user7', '{bcrypt}$2a$10$N5eR.mByFEd11sCGBzXGWuJ4hh2llIc4PIXh9HGSF3108RSOD5bjC', '회원7', 'sjhx.7.77@gmail.com', '+82 10-0000-0007', NULL, 'MEMBER', 'SIGN_UP', NOW(), NOW()),
  ('user8', '{bcrypt}$2a$10$N5eR.mByFEd11sCGBzXGWuJ4hh2llIc4PIXh9HGSF3108RSOD5bjC', '회원8', 'sjhx.7.7.7@gmail.com', '+82 10-0000-0008', NULL, 'MEMBER', 'SIGN_UP', NOW(), NOW()),
  ('user9', '{bcrypt}$2a$10$N5eR.mByFEd11sCGBzXGWuJ4hh2llIc4PIXh9HGSF3108RSOD5bjC', '회원9', 'sj.hx777@gmail.com', '+82 10-0000-0009', NULL, 'MEMBER', 'SIGN_UP', NOW(), NOW()),
  ('user10', '{bcrypt}$2a$10$N5eR.mByFEd11sCGBzXGWuJ4hh2llIc4PIXh9HGSF3108RSOD5bjC', '회원10', 'sj.hx77.7@gmail.com', '+82 10-0000-0010', NULL, 'MEMBER', 'SIGN_UP', NOW(), NOW());

-- 파트너 데이터
INSERT INTO `partner`
  (`user_id`, `profile_name`, `profile_email`, `profile_phone_number`, `profile_picture_image`, `role_type`, `state_type`, `create_date_time`, `update_date_time`)
VALUES
  (2, '777 Art Crew', 'sjhx77.7@gmail.com', '+82 10-0000-0002', NULL, 'PRO', 'SIGN_UP', NOW(), NOW());
INSERT INTO `partner_user`
  (`user_id`, `partner_id`, `role_type`, `state_type`, `create_date_time`, `update_date_time`)
VALUES
  (2, 1, 'MASTER', 'SIGN_UP', NOW(), NOW());

-- 상품 데이터
INSERT INTO `product_group`
  (`partner_id`, `place_name`, `place_address`, `place_latitude`, `place_longitude`, `program_name`, `program_time`, `program_period_start_date`, `program_period_stop_date`, `program_detail_post`, `program_detail_poster_image`, `type`, `state_type`, `create_date_time`, `update_date_time`)
VALUES
  (1, 'OO관', '서울시 OO구 OO로 777', 0.0, 0.0, '색의 조각들 (PIECES OF COLOR)', 60, '2025-07-30', '2025-08-06', '', '', 'EXHIBITION', 'DISPLAYED', NOW(), NOW());
INSERT INTO `product`
  (`product_group_id`, `name`, `note`, `notice`, `price`, `quantity`, `order_quantity`, `order_quantity_limit`, `sale_type`, `sale_state_type`, `sale_stock_state_type`, `state_type`, `create_date_time`, `update_date_time`)
VALUES
  (1, '티켓 패키지 A', '', '', 12000.000000, 100, 6, 2, 'PRICE_TICKET', 'SALE', 'IN_STOCK', 'DISPLAYED', NOW(), NOW()),
  (1, '티켓 패키지 B', '', '', 15000.000000, 100, 2, 2, 'PRICE_TICKET', 'SALE', 'IN_STOCK', 'DISPLAYED', NOW(), NOW());
INSERT INTO `option_group`
  (`product_group_id`, `name`, `note`, `notice`, `type`, `state_type`, `create_date_time`, `update_date_time`)
VALUES
  (1, '한정 뱃지 3종', '', '', 'SINGLE_CHECK', 'DISPLAYED', NOW(), NOW()),
  (1, '한정 포토카드 6종', '', '', 'SINGLE_CHECK', 'DISPLAYED', NOW(), NOW());
INSERT INTO `option`
  (`option_group_id`, `name`, `price`, `create_date_time`, `update_date_time`)
VALUES
  (1, 'Y', 6000.000000, NOW(), NOW()),
  (1, 'N', 0, NOW(), NOW()),
  (2, 'Y', 3000.000000, NOW(), NOW()),
  (2, 'N', 0, NOW(), NOW());
INSERT INTO `product_option_group`
  (`product_id`, `option_group_id`, `create_date_time`, `update_date_time`)
VALUES
  (1, 1, NOW(), NOW()),
  (1, 2, NOW(), NOW()),
  (2, 1, NOW(), NOW()),
  (2, 2, NOW(), NOW());

-- 프로모션 데이터
INSERT INTO `coupon_promotion`
  (`user_id`, `name`, `number`, `stock_quantity`, `stock_quantity_left`, `period_start_date_time`, `period_stop_date_time`, `discount`, `discount_rule`, `discount_date_rule`, `discount_type`, `discount_target_type`, `create_date_time`, `update_date_time`)
VALUES
  (2, '777 아트 크루 얼리버드 프로모션 (5,000원 할인)', '777ARTCREW1', 10, 6, '2025-07-28 10:00:00', '2025-07-29 20:00:00', 5000, 12000, 1, 'FIXED_PRICE', 'ALL', NOW(), NOW()),
  (2, '777 아트 크루 프로모션 (10% 할인)', '777ARTCREW2', 50, 50, '2025-07-30 10:00:00', '2025-08-05 20:00:00', 10, 12000, 1, 'FIXED_PRICE_RATE', 'ALL', NOW(), NOW());
INSERT INTO `coupon`
  (`user_id`, `coupon_promotion_id`, `state_type`, `create_date_time`, `update_date_time`)
VALUES
  (3, 1, 'USE_Y', NOW(), NOW()),
  (4, 1, 'USE_Y', NOW(), NOW()),
  (5, 1, 'USE_Y', NOW(), NOW()),
  (6, 1, 'USE_Y', NOW(), NOW());

-- 주문 데이터
INSERT INTO `order`
  (`user_id`, `coupon_id`, `product_group_id`, `code`, `name`, `number`, `payment_amount`, `payment_product_amount`, `payment_product_discount_amount`, `payment_gateway_key`, `payment_gateway_method`, `payment_gateway_provider`, `payment_gateway_receipt`, `pay_date_time`, `pay_cancel_date_time`, `state_type`, `create_date_time`, `update_date_time`)
VALUES
  (3, 1, 1, '90a79a7b-6a9b-46c5-a463-7d7654691318', '티켓 패키지 A 2매', 'R000001', 31000.000000, 36000.000000, 5000.000000, '55a648ae-14f3-47d7-a51f-34a6087d8ea4', '간편결제', '토스페이', '', '2025-08-01 10:00:00', NULL, 'PAY_COMPLETED', NOW(), NOW());
INSERT INTO `order_product`
  (`order_id`, `product_id`, `price`, `quantity`, `create_date_time`, `update_date_time`)
VALUES
  (1, 1, 12000.000000, 2, NOW(), NOW());
INSERT INTO `order_product_option`
  (`order_product_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (1, 1, 'Y', 6000.000000, NOW(), NOW()),
  (1, 4, 'N', 0.000000, NOW(), NOW());
INSERT INTO `ticket`
  (`order_id`, `order_product_id`, `code`, `name`, `number`, `price`, `state_type`, `use_date_time`, `use_cancel_date_time`, `create_date_time`, `update_date_time`)
VALUES
  (1, 1, '210adeba-4ee0-401a-b58e-1d1543a1d8d9', '티켓 패키지 A', 'T000001', 12000.000000, 'ORDER_COMPLETED', '2025-08-01 18:00:00', NULL, NOW(), NOW());
INSERT INTO `ticket_option`
  (`ticket_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (1, 1, 'Y', 6000.000000, NOW(), NOW()),
  (1, 4, 'N', 0.000000, NOW(), NOW());
INSERT INTO `ticket`
  (`order_id`, `order_product_id`, `code`, `name`, `number`, `price`, `state_type`, `use_date_time`, `use_cancel_date_time`, `create_date_time`, `update_date_time`)
VALUES
  (1, 1, '4397afec-87f7-4c3f-8e23-9a7c1cd1aa11', '티켓 패키지 A', 'T000002', 12000.000000, 'ORDER_COMPLETED', '2025-08-01 18:00:00', NULL, NOW(), NOW());
INSERT INTO `ticket_option`
  (`ticket_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (2, 1, 'Y', 6000.000000, NOW(), NOW()),
  (2, 4, 'N', 0.000000, NOW(), NOW());

INSERT INTO `order`
  (`user_id`, `coupon_id`, `product_group_id`, `code`, `name`, `number`, `payment_amount`, `payment_product_amount`, `payment_product_discount_amount`, `payment_gateway_key`, `payment_gateway_method`, `payment_gateway_provider`, `payment_gateway_receipt`, `pay_date_time`, `pay_cancel_date_time`, `state_type`, `create_date_time`, `update_date_time`)
VALUES
  (4, 2, 1, '9a1872bf-cf2d-4b6c-ad37-99e957ce6e81', '티켓 패키지 B 2매', 'R000002', 25000.000000, 30000.000000, 5000.000000, '73f6bece-1adf-4184-93ab-07e59a7e0145', '간편결제', '토스페이', '', '2025-08-01 10:00:00', NULL, 'PAY_COMPLETED', NOW(), NOW());
INSERT INTO `order_product`
  (`order_id`, `product_id`, `price`, `quantity`, `create_date_time`, `update_date_time`)
VALUES
  (2, 2, 15000.000000, 2, NOW(), NOW());
INSERT INTO `order_product_option`
  (`order_product_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (2, 2, 'N', 0.000000, NOW(), NOW()),
  (2, 4, 'N', 0.000000, NOW(), NOW());
INSERT INTO `ticket`
  (`order_id`, `order_product_id`, `code`, `name`, `number`, `price`, `state_type`, `use_date_time`, `use_cancel_date_time`, `create_date_time`, `update_date_time`)
VALUES
  (2, 2, 'feb4d7bf-cf3a-4771-a9b4-2c8990ac4e2c', '티켓 패키지 B', 'T000003', 15000.000000, 'ORDER_COMPLETED', '2025-08-01 18:00:00', NULL, NOW(), NOW());
INSERT INTO `ticket_option`
  (`ticket_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (3, 2, 'N', 0.000000, NOW(), NOW()),
  (3, 4, 'N', 0.000000, NOW(), NOW());
INSERT INTO `ticket`
  (`order_id`, `order_product_id`, `code`, `name`, `number`, `price`, `state_type`, `use_date_time`, `use_cancel_date_time`, `create_date_time`, `update_date_time`)
VALUES
  (2, 2, '05d870f5-5996-4a18-9b5a-693bc2ba14c8', '티켓 패키지 B', 'T000004', 15000.000000, 'ORDER_COMPLETED', '2025-08-01 18:00:00', NULL, NOW(), NOW());
INSERT INTO `ticket_option`
  (`ticket_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (4, 2, 'N', 0.000000, NOW(), NOW()),
  (4, 4, 'N', 0.000000, NOW(), NOW());

INSERT INTO `order`
  (`user_id`, `coupon_id`, `product_group_id`, `code`, `name`, `number`, `payment_amount`, `payment_product_amount`, `payment_product_discount_amount`, `payment_gateway_key`, `payment_gateway_method`, `payment_gateway_provider`, `payment_gateway_receipt`, `pay_date_time`, `pay_cancel_date_time`, `state_type`, `create_date_time`, `update_date_time`)
VALUES
  (5, 3, 1, 'b3869aa8-8510-4409-9e81-bbc3e25e7350', '티켓 패키지 A 2매', 'R000003', 25000.000000, 30000.000000, 5000.000000, '3f1cbdbc-f3f6-43fe-857b-2d80202f97e9', '간편결제', '토스페이', '', '2025-08-01 10:00:00', NULL, 'PAY_COMPLETED', NOW(), NOW());
INSERT INTO `order_product`
  (`order_id`, `product_id`, `price`, `quantity`, `create_date_time`, `update_date_time`)
VALUES
  (3, 1, 12000.000000, 2, NOW(), NOW());
INSERT INTO `order_product_option`
  (`order_product_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (3, 2, 'N', 0.000000, NOW(), NOW()),
  (3, 3, 'Y', 3000.000000, NOW(), NOW());
INSERT INTO `ticket`
  (`order_id`, `order_product_id`, `code`, `name`, `number`, `price`, `state_type`, `use_date_time`, `use_cancel_date_time`, `create_date_time`, `update_date_time`)
VALUES
  (3, 3, 'a16063e6-c5b4-4086-8143-96182f406da9', '티켓 패키지 A', 'T000005', 12000.000000, 'ORDER_COMPLETED', '2025-08-01 18:00:00', NULL, NOW(), NOW());
INSERT INTO `ticket_option`
  (`ticket_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (5, 2, 'N', 0.000000, NOW(), NOW()),
  (5, 3, 'Y', 3000.000000, NOW(), NOW());
INSERT INTO `ticket`
  (`order_id`, `order_product_id`, `code`, `name`, `number`, `price`, `state_type`, `use_date_time`, `use_cancel_date_time`, `create_date_time`, `update_date_time`)
VALUES
  (3, 3, '9d479dd7-5cb2-4e07-aa2f-22042a8b4fcc', '티켓 패키지 A', 'T000006', 12000.000000, 'ORDER_COMPLETED', '2025-08-01 18:00:00', NULL, NOW(), NOW());
INSERT INTO `ticket_option`
  (`ticket_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (6, 2, 'N', 0.000000, NOW(), NOW()),
  (6, 3, 'Y', 3000.000000, NOW(), NOW());

INSERT INTO `order`
  (`user_id`, `coupon_id`, `product_group_id`, `code`, `name`, `number`, `payment_amount`, `payment_product_amount`, `payment_product_discount_amount`, `payment_gateway_key`, `payment_gateway_method`, `payment_gateway_provider`, `payment_gateway_receipt`, `pay_date_time`, `pay_cancel_date_time`, `state_type`, `create_date_time`, `update_date_time`)
VALUES
  (6, 4, 1, '56f7f085-2d58-4241-9f30-ecd49715ec6c', '티켓 패키지 A 2매', 'R000004', 37000.000000, 42000.000000, 5000.000000, 'a9a728ed-981c-4b96-a435-8739235cf08e', '간편결제', '토스페이', '', '2025-08-01 10:00:00', NULL, 'PAY_COMPLETED', NOW(), NOW());
INSERT INTO `order_product`
  (`order_id`, `product_id`, `price`, `quantity`, `create_date_time`, `update_date_time`)
VALUES
  (4, 1, 12000.000000, 2, NOW(), NOW());
INSERT INTO `order_product_option`
  (`order_product_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (4, 1, 'Y', 6000.000000, NOW(), NOW()),
  (4, 3, 'Y', 3000.000000, NOW(), NOW());
INSERT INTO `ticket`
  (`order_id`, `order_product_id`, `code`, `name`, `number`, `price`, `state_type`, `use_date_time`, `use_cancel_date_time`, `create_date_time`, `update_date_time`)
VALUES
  (4, 3, 'bad513e4-ca92-4cae-b6b9-b9d21ebaa88c', '티켓 패키지 A', 'T000007', 12000.000000, 'ORDER_COMPLETED', '2025-08-01 18:00:00', NULL, NOW(), NOW());
INSERT INTO `ticket_option`
  (`ticket_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (7, 1, 'Y', 6000.000000, NOW(), NOW()),
  (7, 3, 'Y', 3000.000000, NOW(), NOW());
INSERT INTO `ticket`
  (`order_id`, `order_product_id`, `code`, `name`, `number`, `price`, `state_type`, `use_date_time`, `use_cancel_date_time`, `create_date_time`, `update_date_time`)
VALUES
  (3, 3, '9ff04e8d-a05b-4bc7-a1bd-591fc3836b94', '티켓 패키지 A', 'T000008', 12000.000000, 'ORDER_COMPLETED', '2025-08-01 18:00:00', NULL, NOW(), NOW());
INSERT INTO `ticket_option`
  (`ticket_id`, `option_id`, `choice`, `choice_price`, `create_date_time`, `update_date_time`)
VALUES
  (8, 1, 'Y', 6000.000000, NOW(), NOW()),
  (8, 3, 'Y', 3000.000000, NOW(), NOW());
