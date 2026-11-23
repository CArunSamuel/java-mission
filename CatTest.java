class Cat{
	
	private int height;
	
	public void setHeight(int ht){
		if(ht > 9 && ht < 100){
			height = ht;
		}
	}
	
	public int getHeight(){
		return height;
	}
}
public class CatTest{
	public static void main(String[] args){
		
		Cat theCat = new Cat();
		
		theCat.setHeight(27);
		
		System.out.println(theCat.getHeight());
	}
}

/*
private oda basic meaning:

"Indha variable-ah direct-ah outside code access panna koodadhu."

But important:

⚠️ private means "nobody can access"

NOT correct.

class Cat {

    private int height;

    void test() {
        height = 27;    // ✅
    }
}

Inside Cat class
      ↓
private height
      ↓
✅ Allowed


Outside Cat class
      ↓
private height
      ↓
❌ Direct access NOT allowed
*/