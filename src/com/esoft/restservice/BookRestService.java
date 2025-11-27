package com.esoft.restservice;

import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.Book;
import com.esoft.model.College;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/book")

public class BookRestService {

    private static final Logger LOGGER = Logger.getLogger(BookRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    Book save(@RequestBody Book book) {
        LOGGER.info("Saving SubjectBook:" + book);
        try {
            baseService.save(book);
            LOGGER.info("Book saved:" + book);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return book;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody Book book) {
        LOGGER.info("Deleting book:" + book);
        String ret = "Success";
        try {
            baseService.delete(book);
            LOGGER.info("Book deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<Book> getAll() {
        LOGGER.info("Book list Requested");
        List<Book> retList = (List) baseService.loadAll(Book.class);
        return retList;
    }

    @RequestMapping(value = "/getBySubject", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    List<Book> getSubjectBooks(@RequestBody Long subjectId) {

        LOGGER.info("Get Books for Subject Id:" + subjectId);
        List<Book> books = null;
        try {
            books = (List) baseService.findActiveByParentsIds(Book.class, "subject", subjectId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return books;
        }
    }
}

