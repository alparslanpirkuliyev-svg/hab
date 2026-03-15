Zamika:
        luxService.foodDelivery((UltraLuxRoom) ultraLuxRoom);
        luxService.free((UltraLuxRoom) ultraLuxRoom);
        System.out.println();

// The following would cause compilation error (as expected):
// luxService.foodDelivery(economyRoom); // Cannot order food from non-luxury room
// luxService.foodDelivery(standardRoom); // Cannot order food from non-luxury room

        System.out.println("Note: Cannot call foodDelivery() on EconomyRoom or StandardRoom");
        System.out.println("(This is enforced by compile-time type checking)");
    }
            }