package com.iispl.utility;

import com.iispl.entity.Tshirt;
import com.iispl.exceptions.TshirtException;
import com.iispl.entity.Fabric;

public class LaundryUtility {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Fabric fabric = new Tshirt("Cotton");
		try {
			fabric.washFabric(fabric);
		}catch(TshirtException e) {
			System.out.println(e.getMessage());
		}
	}

}
