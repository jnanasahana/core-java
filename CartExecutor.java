class CartExecutor {
    public static void main(String[] args) {
        
        // c1
        Cart c1 = new Cart();
        c1.cartId = "CRT-001";
        c1.itemCount = 3;
        c1.lastUpdated = "2024-03-30";
        c1.isDiscountApplied = true;

        Order o1 = new Order();
        c1.order = o1;
        o1.orderId = "ORD-9901";
        o1.orderDate = "2024-03-30";
        o1.totalAmount = 150.50;
        o1.paymentStatus = "Paid";
        o1.deliveryAddress = "123 Maple St, NY";
        c1.showCartDetails();

        // c2
        Cart c2 = new Cart();
        c2.cartId = "CRT-002";
        c2.itemCount = 1;
        c2.lastUpdated = "2024-03-30";
        c2.isDiscountApplied = false;

        Order o2 = new Order();
        c2.order = o2;
        o2.orderId = "ORD-9902";
        o2.orderDate = "2024-03-30";
        o2.totalAmount = 25.00;
        o2.paymentStatus = "Pending";
        o2.deliveryAddress = "456 Oak Rd, CA";
        c2.showCartDetails();

        // c3
        Cart c3 = new Cart();
        c3.cartId = "CRT-003";
        c3.itemCount = 5;
        c3.lastUpdated = "2024-03-29";
        c3.isDiscountApplied = true;

        Order o3 = new Order();
        c3.order = o3;
        o3.orderId = "ORD-9903";
        o3.orderDate = "2024-03-29";
        o3.totalAmount = 540.00;
        o3.paymentStatus = "Paid";
        o3.deliveryAddress = "789 Pine Ave, TX";
        c3.showCartDetails();

        // c4
        Cart c4 = new Cart();
        c4.cartId = "CRT-004";
        c4.itemCount = 2;
        c4.lastUpdated = "2024-03-28";
        c4.isDiscountApplied = false;

        Order o4 = new Order();
        c4.order = o4;
        o4.orderId = "ORD-9904";
        o4.orderDate = "2024-03-28";
        o4.totalAmount = 80.20;
        o4.paymentStatus = "Cancelled";
        o4.deliveryAddress = "101 Cedar Ln, WA";
        c4.showCartDetails();

        // c5
        Cart c5 = new Cart();
        c5.cartId = "CRT-005";
        c5.itemCount = 10;
        c5.lastUpdated = "2024-03-30";
        c5.isDiscountApplied = true;

        Order o5 = new Order();
        c5.order = o5;
        o5.orderId = "ORD-9905";
        o5.orderDate = "2024-03-30";
        o5.totalAmount = 1200.99;
        o5.paymentStatus = "Paid";
        o5.deliveryAddress = "202 Birch Dr, FL";
        c5.showCartDetails();

        // c6
        Cart c6 = new Cart();
        c6.cartId = "CRT-006";
        c6.itemCount = 4;
        c6.lastUpdated = "2024-03-27";
        c6.isDiscountApplied = false;

        Order o6 = new Order();
        c6.order = o6;
        o6.orderId = "ORD-9906";
        o6.orderDate = "2024-03-27";
        o6.totalAmount = 45.50;
        o6.paymentStatus = "Paid";
        o6.deliveryAddress = "303 Elm St, IL";
        c6.showCartDetails();

        // c7
        Cart c7 = new Cart();
        c7.cartId = "CRT-007";
        c7.itemCount = 2;
        c7.lastUpdated = "2024-03-29";
        c7.isDiscountApplied = true;

        Order o7 = new Order();
        c7.order = o7;
        o7.orderId = "ORD-9907";
        o7.orderDate = "2024-03-29";
        o7.totalAmount = 210.00;
        o7.paymentStatus = "Shipped";
        o7.deliveryAddress = "404 Willow Ct, OH";
        c7.showCartDetails();

        // c8
        Cart c8 = new Cart();
        c8.cartId = "CRT-008";
        c8.itemCount = 1;
        c8.lastUpdated = "2024-03-30";
        c8.isDiscountApplied = false;

        Order o8 = new Order();
        c8.order = o8;
        o8.orderId = "ORD-9908";
        o8.orderDate = "2024-03-30";
        o8.totalAmount = 15.00;
        o8.paymentStatus = "Pending";
        o8.deliveryAddress = "505 Ash Blvd, MI";
        c8.showCartDetails();

        // c9 (Corrected typo where you were assigning to c1 instead of c9)
        Cart c9 = new Cart();
        c9.cartId = "CRT-009";
        c9.itemCount = 6;
        c9.lastUpdated = "2024-03-25";
        c9.isDiscountApplied = true;

        Order o9 = new Order();
        c9.order = o9;
        o9.orderId = "ORD-9909";
        o9.orderDate = "2024-03-26";
        o9.totalAmount = 350.00;
        o9.paymentStatus = "Paid";
        o9.deliveryAddress = "606 Spruce St, GA";
        c9.showCartDetails();

        // c10
        Cart c10 = new Cart();
        c10.cartId = "CRT-010";
        c10.itemCount = 3;
        c10.lastUpdated = "2024-03-30";
        c10.isDiscountApplied = true;

        Order o10 = new Order();
        c10.order = o10;
        o10.orderId = "ORD-9910";
        o10.orderDate = "2024-03-30";
        o10.totalAmount = 99.99;
        o10.paymentStatus = "Paid";
        o10.deliveryAddress = "707 Cherry Dr, NC";
        c10.showCartDetails();

        // c11
        Cart c11 = new Cart();
        c11.cartId = "CRT-011";
        c11.itemCount = 2;
        c11.lastUpdated = "2024-03-29";
        c11.isDiscountApplied = false;

        Order o11 = new Order();
        c11.order = o11;
        o11.orderId = "ORD-9911";
        o11.orderDate = "2024-03-30";
        o11.totalAmount = 45.00;
        o11.paymentStatus = "Paid";
        o11.deliveryAddress = "808 Walnut St, VA";
        c11.showCartDetails();

        // c12
        Cart c12 = new Cart();
        c12.cartId = "CRT-012";
        c12.itemCount = 8;
        c12.lastUpdated = "2024-03-28";
        c12.isDiscountApplied = true;

        Order o12 = new Order();
        c12.order = o12;
        o12.orderId = "ORD-9912";
        o12.orderDate = "2024-03-29";
        o12.totalAmount = 880.50;
        o12.paymentStatus = "Paid";
        o12.deliveryAddress = "909 Poplar Ln, NJ";
        c12.showCartDetails();

        // c13
        Cart c13 = new Cart();
        c13.cartId = "CRT-013";
        c13.itemCount = 4;
        c13.lastUpdated = "2024-03-27";
        c13.isDiscountApplied = false;

        Order o13 = new Order();
        c13.order = o13;
        o13.orderId = "ORD-9913";
        o13.orderDate = "2024-03-28";
        o13.totalAmount = 120.00;
        o13.paymentStatus = "Shipped";
        o13.deliveryAddress = "111 Redwood Rd, AZ";
        c13.showCartDetails();

        // c14
        Cart c14 = new Cart();
        c14.cartId = "CRT-014";
        c14.itemCount = 1;
        c14.lastUpdated = "2024-03-30";
        c14.isDiscountApplied = false;

        Order o14 = new Order();
        c14.order = o14;
        o14.orderId = "ORD-9914";
        o14.orderDate = "2024-03-30";
        o14.totalAmount = 300.00;
        o14.paymentStatus = "Pending";
        o14.deliveryAddress = "222 Sequoia Dr, NV";
        c14.showCartDetails();

        // c15
        Cart c15 = new Cart();
        c15.cartId = "CRT-015";
        c15.itemCount = 6;
        c15.lastUpdated = "2024-03-25";
        c15.isDiscountApplied = true;

        Order o15 = new Order();
        c15.order = o15;
        o15.orderId = "ORD-9915";
        o15.orderDate = "2024-03-26";
        o15.totalAmount = 450.00;
        o15.paymentStatus = "Paid";
        o15.deliveryAddress = "333 Juniper Ln, OR";
        c15.showCartDetails();

        // c16
        Cart c16 = new Cart();
        c16.cartId = "CRT-016";
        c16.itemCount = 2;
        c16.lastUpdated = "2024-03-24";
        c16.isDiscountApplied = false;

        Order o16 = new Order();
        c16.order = o16;
        o16.orderId = "ORD-9916";
        o16.orderDate = "2024-03-25";
        o16.totalAmount = 55.00;
        o16.paymentStatus = "Paid";
        o16.deliveryAddress = "444 Aspen Rd, CO";
        c16.showCartDetails();

        // c17
        Cart c17 = new Cart();
        c17.cartId = "CRT-017";
        c17.itemCount = 9;
        c17.lastUpdated = "2024-03-23";
        c17.isDiscountApplied = true;

        Order o17 = new Order();
        c17.order = o17;
        o17.orderId = "ORD-9917";
        o17.orderDate = "2024-03-24";
        o17.totalAmount = 999.00;
        o17.paymentStatus = "Shipped";
        o17.deliveryAddress = "555 Sycamore Dr, UT";
        c17.showCartDetails();

        // c18
        Cart c18 = new Cart();
        c18.cartId = "CRT-018";
        c18.itemCount = 3;
        c18.lastUpdated = "2024-03-22";
        c18.isDiscountApplied = false;

        Order o18 = new Order();
        c18.order = o18;
        o18.orderId = "ORD-9918";
        o18.orderDate = "2024-03-23";
        o18.totalAmount = 67.50;
        o18.paymentStatus = "Paid";
        o18.deliveryAddress = "666 Hickory Ct, ID";
        c18.showCartDetails();

        // c19
        Cart c19 = new Cart();
        c19.cartId = "CRT-019";
        c19.itemCount = 1;
        c19.lastUpdated = "2024-03-21";
        c19.isDiscountApplied = true;

        Order o19 = new Order();
        c19.order = o19;
        o19.orderId = "ORD-9919";
        o19.orderDate = "2024-03-22";
        o19.totalAmount = 12.00;
        o19.paymentStatus = "Paid";
        o19.deliveryAddress = "777 Dogwood Ln, MT";
        c19.showCartDetails();

        // c20
        Cart c20 = new Cart();
        c20.cartId = "CRT-020";
        c20.itemCount = 4;
        c20.lastUpdated = "2024-03-20";
        c20.isDiscountApplied = false;

        Order o20 = new Order();
        c20.order = o20;
        o20.orderId = "ORD-9920";
        o20.orderDate = "2024-03-21";
        o20.totalAmount = 145.00;
        o20.paymentStatus = "Paid";
        o20.deliveryAddress = "888 Magnolia Rd, TN";
        c20.showCartDetails();

        // c21
        Cart c21 = new Cart();
        c21.cartId = "CRT-021";
        c21.itemCount = 7;
        c21.lastUpdated = "2024-03-19";
        c21.isDiscountApplied = true;

        Order o21 = new Order();
        c21.order = o21;
        o21.orderId = "ORD-9921";
        o21.orderDate = "2024-03-20";
        o21.totalAmount = 750.00;
        o21.paymentStatus = "Shipped";
        o21.deliveryAddress = "999 Palm Blvd, SC";
        c21.showCartDetails();

        // c22
        Cart c22 = new Cart();
        c22.cartId = "CRT-022";
        c22.itemCount = 2;
        c22.lastUpdated = "2024-03-18";
        c22.isDiscountApplied = false;

        Order o22 = new Order();
        c22.order = o22;
        o22.orderId = "ORD-9922";
        o22.orderDate = "2024-03-19";
        o22.totalAmount = 34.00;
        o22.paymentStatus = "Paid";
        o22.deliveryAddress = "112 Oakwood Ln, AR";
        c22.showCartDetails();

        // c23
        Cart c23 = new Cart();
        c23.cartId = "CRT-023";
        c23.itemCount = 5;
        c23.lastUpdated = "2024-03-17";
        c23.isDiscountApplied = true;

        Order o23 = new Order();
        c23.order = o23;
        o23.orderId = "ORD-9923";
        o23.orderDate = "2024-03-18";
        o23.totalAmount = 290.00;
        o23.paymentStatus = "Paid";
        o23.deliveryAddress = "223 Pinecone Rd, KY";
        c23.showCartDetails();

        // c24
        Cart c24 = new Cart();
        c24.cartId = "CRT-024";
        c24.itemCount = 1;
        c24.lastUpdated = "2024-03-16";
        c24.isDiscountApplied = false;

        Order o24 = new Order();
        c24.order = o24;
        o24.orderId = "ORD-9924";
        o24.orderDate = "2024-03-17";
        o24.totalAmount = 19.99;
        o24.paymentStatus = "Paid";
        o24.deliveryAddress = "334 Laurel St, MS";
        c24.showCartDetails();

        // c25
        Cart c25 = new Cart();
        c25.cartId = "CRT-025";
        c25.itemCount = 12;
        c25.lastUpdated = "2024-03-15";
        c25.isDiscountApplied = true;

        Order o25 = new Order();
        c25.order = o25;
        o25.orderId = "ORD-9925";
        o25.orderDate = "2024-03-16";
        o25.totalAmount = 1500.00;
        o25.paymentStatus = "Paid";
        o25.deliveryAddress = "445 Willow Ct, OK";
        c25.showCartDetails();

        // c26
        Cart c26 = new Cart();
        c26.cartId = "CRT-026";
        c26.itemCount = 3;
        c26.lastUpdated = "2024-03-14";
        c26.isDiscountApplied = false;

        Order o26 = new Order();
        c26.order = o26;
        o26.orderId = "ORD-9926";
        o26.orderDate = "2024-03-15";
        o26.totalAmount = 60.00;
        o26.paymentStatus = "Returned";
        o26.deliveryAddress = "556 Cypress Dr, NM";
        c26.showCartDetails();

        // c27
        Cart c27 = new Cart();
        c27.cartId = "CRT-027";
        c27.itemCount = 2;
        c27.lastUpdated = "2024-03-13";
        c27.isDiscountApplied = true;

        Order o27 = new Order();
        c27.order = o27;
        o27.orderId = "ORD-9927";
        o27.orderDate = "2024-03-14";
        o27.totalAmount = 110.00;
        o27.paymentStatus = "Paid";
        o27.deliveryAddress = "667 Hawthorn Ln, KS";
        c27.showCartDetails();

        // c28
        Cart c28 = new Cart();
        c28.cartId = "CRT-028";
        c28.itemCount = 4;
        c28.lastUpdated = "2024-03-12";
        c28.isDiscountApplied = false;

        Order o28 = new Order();
        c28.order = o28;
        o28.orderId = "ORD-9928";
        o28.orderDate = "2024-03-13";
        o28.totalAmount = 135.50;
        o28.paymentStatus = "Paid";
        o28.deliveryAddress = "778 Ivy Rd, NE";
        c28.showCartDetails();

        // c29
        Cart c29 = new Cart();
        c29.cartId = "CRT-029";
        c29.itemCount = 1;
        c29.lastUpdated = "2024-03-11";
        c29.isDiscountApplied = true;

        Order o29 = new Order();
        c29.order = o29;
        o29.orderId = "ORD-9929";
        o29.orderDate = "2024-03-12";
        o29.totalAmount = 8.00;
        o29.paymentStatus = "Paid";
        o29.deliveryAddress = "889 Clover Ln, SD";
        c29.showCartDetails();
    }
}