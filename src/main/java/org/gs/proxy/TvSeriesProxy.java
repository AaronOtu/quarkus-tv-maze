package org.gs.proxy;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.gs.model.TvSeries;

@Path("/singlesearch/")
@Produces(MediaType.APPLICATION_JSON)
@RegisterRestClient
//below is one way or it's places in the application property
//@RegisterRestClient(baseUri ="https://api.tvmaze.com/")
public interface TvSeriesProxy {
    //https://api.tvmaze.com/singlesearch/shows
    @GET
    @Path("/shows")
    TvSeries get(@QueryParam("q") String title);
}
