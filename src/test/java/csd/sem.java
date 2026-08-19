package csd;

public class sem {
	@Test
	Run|Debug
	public void textlogin()
	{
		sem mysem=new sem();
		Assert.assertEquals(0,mysem.userLogin("abc","abc123"));
	}
	@Test
	Run|Debug
	public void testlogin()
	{
		sem mysem=new sem();
		{
		Assert.assertEquals(1,mysem.userLogin("abc","abc123"));		
	    }

}
