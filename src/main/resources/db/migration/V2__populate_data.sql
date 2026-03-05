INSERT INTO raw_material (id, name, stock_quantity) VALUES
('11111111-1111-1111-1111-111111111111', 'Madeira', 100.00),
('22222222-2222-2222-2222-222222222222', 'Aço', 500.00),
('33333333-3333-3333-3333-333333333333', 'Plástico', 200.00),
('44444444-4444-4444-4444-444444444444', 'Tecido', 150.00),
('55555555-5555-5555-5555-555555555555', 'Espuma', 80.00);

INSERT INTO product (id, name, price) VALUES
('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'Cadeira de Escritório', 350.00),
('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 'Mesa de Jantar', 1200.00),
('cccccccc-cccc-cccc-cccc-cccccccccccc', 'Sofá 3 Lugares', 2500.00),
('dddddddd-dddd-dddd-dddd-dddddddddddd', 'Estante de Livros', 450.00),
('eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 'Cama de Casal', 1800.00),
('ffffffff-ffff-ffff-ffff-ffffffffffff', 'Guarda-Roupa', 2200.00),
('gggggggg-gggg-gggg-gggg-gggggggggggg', 'Mesa de Centro', 300.00),
('hhhhhhhh-hhhh-hhhh-hhhh-hhhhhhhhhhhh', 'Poltrona', 800.00),
('iiiiiiii-iiii-iiii-iiii-iiiiiiiiiiii', 'Rack para TV', 600.00),
('jjjjjjjj-jjjj-jjjj-jjjj-jjjjjjjjjjjj', 'Escrivaninha', 400.00);

INSERT INTO product_raw_material (id, product_id, raw_material_id, quantity_required) VALUES
('r1r1r1r1-r1r1-r1r1-r1r1-r1r1r1r1r1r1', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', '22222222-2222-2222-2222-222222222222', 2.00),
('r2r2r2r2-r2r2-r2r2-r2r2-r2r2r2r2r2r2', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', '44444444-4444-4444-4444-444444444444', 1.50),
('r3r3r3r3-r3r3-r3r3-r3r3-r3r3r3r3r3r3', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', '55555555-5555-5555-5555-555555555555', 0.50),
('r4r4r4r4-r4r4-r4r4-r4r4-r4r4r4r4r4r4', 'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', '11111111-1111-1111-1111-111111111111', 10.00),
('r5r5r5r5-r5r5-r5r5-r5r5-r5r5r5r5r5r5', 'cccccccc-cccc-cccc-cccc-cccccccccccc', '11111111-1111-1111-1111-111111111111', 5.00),
('r6r6r6r6-r6r6-r6r6-r6r6-r6r6r6r6r6r6', 'cccccccc-cccc-cccc-cccc-cccccccccccc', '44444444-4444-4444-4444-444444444444', 8.00),
('r7r7r7r7-r7r7-r7r7-r7r7-r7r7r7r7r7r7', 'cccccccc-cccc-cccc-cccc-cccccccccccc', '55555555-5555-5555-5555-555555555555', 3.00),
('r8r8r8r8-r8r8-r8r8-r8r8-r8r8r8r8r8r8', 'dddddddd-dddd-dddd-dddd-dddddddddddd', '11111111-1111-1111-1111-111111111111', 4.00),
('r9r9r9r9-r9r9-r9r9-r9r9-r9r9r9r9r9r9', 'dddddddd-dddd-dddd-dddd-dddddddddddd', '22222222-2222-2222-2222-222222222222', 1.00),
('r10r10r1-r10r-r10r-r10r-r10r10r10r10', 'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', '11111111-1111-1111-1111-111111111111', 12.00),
('r11r11r1-r11r-r11r-r11r-r11r11r11r11', 'ffffffff-ffff-ffff-ffff-ffffffffffff', '11111111-1111-1111-1111-111111111111', 15.00),
('r12r12r1-r12r-r12r-r12r-r12r12r12r12', 'ffffffff-ffff-ffff-ffff-ffffffffffff', '33333333-3333-3333-3333-333333333333', 2.00),
('r13r13r1-r13r-r13r-r13r-r13r13r13r13', 'gggggggg-gggg-gggg-gggg-gggggggggggg', '11111111-1111-1111-1111-111111111111', 2.00),
('r14r14r1-r14r-r14r-r14r-r14r14r14r14', 'gggggggg-gggg-gggg-gggg-gggggggggggg', '22222222-2222-2222-2222-222222222222', 1.00),
('r15r15r1-r15r-r15r-r15r-r15r15r15r15', 'hhhhhhhh-hhhh-hhhh-hhhh-hhhhhhhhhhhh', '44444444-4444-4444-4444-444444444444', 3.00),
('r16r16r1-r16r-r16r-r16r-r16r16r16r16', 'hhhhhhhh-hhhh-hhhh-hhhh-hhhhhhhhhhhh', '55555555-5555-5555-5555-555555555555', 1.00),
('r17r17r1-r17r-r17r-r17r-r17r17r17r17', 'iiiiiiii-iiii-iiii-iiii-iiiiiiiiiiii', '11111111-1111-1111-1111-111111111111', 6.00),
('r18r18r1-r18r-r18r-r18r-r18r18r18r18', 'jjjjjjjj-jjjj-jjjj-jjjj-jjjjjjjjjjjj', '11111111-1111-1111-1111-111111111111', 3.00),
('r19r19r1-r19r-r19r-r19r-r19r19r19r19', 'jjjjjjjj-jjjj-jjjj-jjjj-jjjjjjjjjjjj', '22222222-2222-2222-2222-222222222222', 1.00);
