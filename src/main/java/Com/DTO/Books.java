package Com.DTO;


public class Books  {
	
	private int id;
	private String bname;
	private String aname;
	private String category;
	private int bprice;
	private int bquan;
	private String status;
	
	public Books() {
		// TODO Auto-generated constructor stub
	}
//	public Books(int id, String bookName, String authorName,
//            String category, String price, String quantity, String status) {
//   // assign fields here
//}
	public Books(int id, String bookName, String authorName,
            String category, String price, String quantity, String status) {

   this.id = id;
   this.bname = bookName;
   this.aname = authorName;
   this.category = category;
   this.bprice = Integer.parseInt(price);
   this.bquan = Integer.parseInt(quantity);
   this.status = status;
}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBname() {
		return bname;
	}

	public void setBname(String bname) {
		this.bname = bname;
	}

	public String getAname() {
		return aname;
	}

	public void setAname(String aname) {
		this.aname = aname;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getBprice() {
		return bprice;
	}

	public void setBprice(int bprice) {
		this.bprice = bprice;
	}

	public int getBquan() {
		return bquan;
	}

	public void setBquan(int bquan) {
		this.bquan = bquan;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
}
