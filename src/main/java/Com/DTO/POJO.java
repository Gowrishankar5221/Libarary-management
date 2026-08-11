package Com.DTO;

import java.time.format.DateTimeFormatter;

public class POJO {
	private int id;
	private String name;
	private String password;
	private String loct;
	private long mobile;
	private DateTimeFormatter itime;
	private DateTimeFormatter rtime;
	
	public POJO() {
		// TODO Auto-generated constructor stub
	}

	public POJO(int id, String name, String password, String loct, long mobile, DateTimeFormatter itime,
			DateTimeFormatter rtime) {
		super();
		this.id = id;
		this.name = name;
		this.password = password;
		this.loct = loct;
		this.mobile = mobile;
		this.itime = itime;
		this.rtime = rtime;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getLoct() {
		return loct;
	}

	public void setLoct(String loct) {
		this.loct = loct;
	}

	public long getMobile() {
		return mobile;
	}

	public void setMobile(long mobile) {
		this.mobile = mobile;
	}

	public DateTimeFormatter getItime() {
		return itime;
	}

	public void setItime(DateTimeFormatter itime) {
		this.itime = itime;
	}

	public DateTimeFormatter getRtime() {
		return rtime;
	}

	public void setRtime(DateTimeFormatter rtime) {
		this.rtime = rtime;
	}

	

	

	
}
