package com.esoft.listener;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.esoft.dao.BaseDao;
import com.esoft.dao.TimeSheetDao;
import com.esoft.model.StudentTuitionVO;
import com.esoft.model.TimeSheetPeriod;
import com.esoft.service.BaseService;

@Component
public class TimeSheetPeriodCreator {

	@Autowired
	BaseService baseService;

	@Autowired
	@Qualifier("timeSheetDao")
	private TimeSheetDao timeSheetDao;

	Map<String, List<StudentTuitionVO>> payInfoMap = new HashMap<>();

	@Scheduled(fixedDelay = 50000000)
	public void createTimeSheetPeriod() {
		TimeSheetPeriod timeSheetPeriod = (TimeSheetPeriod) timeSheetDao.findByDates(TimeSheetPeriod.class,
				firstDayOfWeek(1), firstDayOfWeek(7));

		if (timeSheetPeriod == null) {
			timeSheetPeriod = new TimeSheetPeriod(null, firstDayOfWeek(1), firstDayOfWeek(7));
			baseService.save(timeSheetPeriod);
		}
	}

	private Date firstDayOfWeek(int index) {
		Calendar calendar = Calendar.getInstance();
		calendar.set(Calendar.DAY_OF_WEEK, index);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);
		return calendar.getTime();
	}
	
	public static void main(String[] args) {
		System.out.println("Begin Dates:  " +new TimeSheetPeriodCreator().firstDayOfWeek(1));
		System.out.println("End Dates:  " +new TimeSheetPeriodCreator().firstDayOfWeek(7));
	}
}
