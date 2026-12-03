package com;

public class ClassB {

	int no;
	String name;

	public ClassB(int no, String name) {
		this.no = no;
		this.name = name;
	}
	
	

//	@Override
//	public boolean equals(Object obj) {
//		ClassB b = (ClassB) obj;
//
//		int Bno = b.no;
//		String Bname = b.name;
//
//		if (this.no == Bno && this.name.equals(Bname)) {
//			return true;
//		}
//		return false;
//	}

//	@Override
//	public int hashCode() {
//		final int prime = 31;
//		int result = 1;
//		result = prime * result + ((name == null) ? 0 : name.hashCode());
//		result = prime * result + no;
//		return result;
//	}



	@Override
	public boolean equals(Object obj) {
		
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ClassB other = (ClassB) obj;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		if (no != other.no)
			return false;
		return true;
	}



	public static void main(String[] args) {
		ClassB b1 = new ClassB(24, "aaa");
		ClassB b2 = new ClassB(25, "bbb");
		ClassB b3 = new ClassB(24, "aaa");
		ClassB b4 = new ClassB(25, "bbb");
		ClassB b5 = b1;

		System.out.println(b1 == b2);
		System.out.println(b1 == b3);
		System.out.println(b5 == b1);
		System.out.println(b2.equals(b3));
		System.out.println(b1.equals(b3));
		System.out.println(b4.equals(b2));
		System.out.println(b2.equals(b1));
	}

}
