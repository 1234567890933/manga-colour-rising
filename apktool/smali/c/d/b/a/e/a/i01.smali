.class public final Lc/d/b/a/e/a/i01;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<AdT:",
        "Ljava/lang/Object;",
        "AdapterT:",
        "Ljava/lang/Object;",
        "ListenerT::Lc/d/b/a/e/a/a60;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/hv0<",
        "TAdT;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/jv0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/jv0<",
            "TAdapterT;T",
            "ListenerT;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/pv0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/pv0<",
            "TAdT;TAdapterT;T",
            "ListenerT;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/bk1;

.field public final d:Lc/d/b/a/e/a/dt1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/bk1;Lc/d/b/a/e/a/dt1;Lc/d/b/a/e/a/jv0;Lc/d/b/a/e/a/pv0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/bk1;",
            "Lc/d/b/a/e/a/dt1;",
            "Lc/d/b/a/e/a/jv0<",
            "TAdapterT;T",
            "ListenerT;",
            ">;",
            "Lc/d/b/a/e/a/pv0<",
            "TAdT;TAdapterT;T",
            "ListenerT;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/i01;->c:Lc/d/b/a/e/a/bk1;

    iput-object p2, p0, Lc/d/b/a/e/a/i01;->d:Lc/d/b/a/e/a/dt1;

    iput-object p4, p0, Lc/d/b/a/e/a/i01;->b:Lc/d/b/a/e/a/pv0;

    iput-object p3, p0, Lc/d/b/a/e/a/i01;->a:Lc/d/b/a/e/a/jv0;

    return-void
.end method

.method public static final c(Ljava/lang/String;I)Ljava/lang/String;
    .locals 2

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    add-int/lit8 v0, v0, 0x1f

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v0, "Error from: "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ", code: "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Z
    .locals 0

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->s:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Lc/d/b/a/e/a/ct1;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/wf1;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "TAdT;>;"
        }
    .end annotation

    const-class v0, Lcom/google/ads/mediation/admob/AdMobAdapter;

    iget-object v1, p2, Lc/d/b/a/e/a/wf1;->s:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :catch_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    :try_start_0
    iget-object v3, p0, Lc/d/b/a/e/a/i01;->a:Lc/d/b/a/e/a/jv0;

    iget-object v4, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-interface {v3, v2, v4}, Lc/d/b/a/e/a/jv0;->a(Ljava/lang/String;Lorg/json/JSONObject;)Lc/d/b/a/e/a/kv0;

    move-result-object v1
    :try_end_0
    .catch Lc/d/b/a/e/a/qg1; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_1

    new-instance p1, Lc/d/b/a/e/a/jy0;

    invoke-direct {p1}, Lc/d/b/a/e/a/jy0;-><init>()V

    .line 1
    new-instance p2, Lc/d/b/a/e/a/xs1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    return-object p2

    .line 2
    :cond_1
    new-instance v2, Lc/d/b/a/e/a/dn;

    invoke-direct {v2}, Lc/d/b/a/e/a/dn;-><init>()V

    new-instance v3, Lc/d/b/a/e/a/h01;

    invoke-direct {v3, p0, v1, v2}, Lc/d/b/a/e/a/h01;-><init>(Lc/d/b/a/e/a/i01;Lc/d/b/a/e/a/kv0;Lc/d/b/a/e/a/dn;)V

    iget-object v4, v1, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    invoke-interface {v4, v3}, Lc/d/b/a/e/a/a60;->P1(Lc/d/b/a/e/a/h01;)V

    iget-boolean v3, p2, Lc/d/b/a/e/a/wf1;->H:Z

    if-eqz v3, :cond_3

    iget-object v3, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v3, v3, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v3, v3, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object v3, v3, Lc/d/b/a/e/a/ds2;->n:Landroid/os/Bundle;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v4

    if-nez v4, :cond_2

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0, v4}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_2
    const/4 v0, 0x1

    const-string v3, "render_test_ad_label"

    invoke-virtual {v4, v3, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    :cond_3
    iget-object v0, p0, Lc/d/b/a/e/a/i01;->c:Lc/d/b/a/e/a/bk1;

    sget-object v3, Lc/d/b/a/e/a/vj1;->p:Lc/d/b/a/e/a/vj1;

    new-instance v4, Lc/d/b/a/e/a/f01;

    invoke-direct {v4, p0, p1, p2, v1}, Lc/d/b/a/e/a/f01;-><init>(Lc/d/b/a/e/a/i01;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)V

    iget-object v5, p0, Lc/d/b/a/e/a/i01;->d:Lc/d/b/a/e/a/dt1;

    invoke-static {v4, v5, v3, v0}, Lc/d/b/a/e/a/wh1;->c1(Lc/d/b/a/e/a/hj1;Lc/d/b/a/e/a/dt1;Ljava/lang/Object;Lc/d/b/a/e/a/tj1;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    sget-object v3, Lc/d/b/a/e/a/vj1;->q:Lc/d/b/a/e/a/vj1;

    .line 3
    invoke-virtual {v0}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v4

    iget-object v0, v0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    invoke-virtual {v0, v3, v4}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    .line 4
    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/sj1;->c(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    sget-object v2, Lc/d/b/a/e/a/vj1;->r:Lc/d/b/a/e/a/vj1;

    .line 5
    invoke-virtual {v0}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v3

    iget-object v0, v0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object v0

    .line 6
    new-instance v2, Lc/d/b/a/e/a/g01;

    invoke-direct {v2, p0, p1, p2, v1}, Lc/d/b/a/e/a/g01;-><init>(Lc/d/b/a/e/a/i01;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)V

    .line 7
    new-instance p1, Lc/d/b/a/e/a/nj1;

    invoke-direct {p1, v2}, Lc/d/b/a/e/a/nj1;-><init>(Lc/d/b/a/e/a/gj1;)V

    .line 8
    iget-object p2, v0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 9
    iget-object p2, p2, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 10
    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object p1

    return-object p1
.end method
