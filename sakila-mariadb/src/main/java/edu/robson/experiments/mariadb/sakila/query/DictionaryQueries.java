package edu.robson.experiments.mariadb.sakila.query;

import edu.robson.experiments.mariadb.entity.sakila.tables.*;
import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import edu.robson.experiments.mariadb.entity.sakila.tables.pojos.Category;

import java.util.List;

import static edu.robson.experiments.mariadb.entity.sakila.tables.Category.CATEGORY;
import static edu.robson.experiments.mariadb.entity.sakila.tables.Country.COUNTRY;
import static edu.robson.experiments.mariadb.entity.sakila.tables.Language.LANGUAGE;
import static edu.robson.experiments.mariadb.entity.sakila.tables.Staff.STAFF;
import static edu.robson.experiments.mariadb.entity.sakila.tables.Store.STORE;

/**
 * Basic dictionary table queries where the amount of a data allows to return everything at once.
 */
public class DictionaryQueries {
    protected final DSLContext ctx;

    public DictionaryQueries(DSLContext ctx) {
        this.ctx = ctx;
    }

    public List<Category> listCategory() {
        return ctx.select(DSL.asterisk())
                .from(CATEGORY)
                .orderBy(CATEGORY.NAME)
                .fetchInto(Category.class);
    }

    public List<Staff> listStaff() {
        return ctx.select(DSL.asterisk())
                .from(STAFF)
                .orderBy(STAFF.LAST_NAME, STAFF.FIRST_NAME)
                .fetchInto(Staff.class);
    }

    public List<Store> listStore() {
        return ctx.select(DSL.asterisk())
                .from(STORE)
                .orderBy(STORE.STORE_ID)
                .fetchInto(Store.class);
    }

    public List<Country> listCountry() {
        return ctx.select(DSL.asterisk())
                .from(COUNTRY)
                .orderBy(COUNTRY.COUNTRY_)
                .fetchInto(Country.class);
    }

    public List<Language> listLanguage() {
        return ctx.select(DSL.asterisk())
                .from(LANGUAGE)
                .orderBy(LANGUAGE.NAME)
                .fetchInto(Language.class);
    }
}
