public class SampleTests {

    @Test(name = "Test Addition", enabled = true)
    @Before()
    @BeforeClass()
    @After()
    @AfterClass()
    public void testAddition() {
        System.out.println("Inside testAddition");
        // Your test logic here
    }

    @Test(name = "Test Subtraction", enabled = false)
    public void testSubtraction() {
        System.out.println("Inside testSubtraction");
        // This test won't be run because it's disabled
    }
}

