.class public final synthetic Lc/d/b/a/e/a/kc;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/mc;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mc;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/kc;->a:Lc/d/b/a/e/a/mc;

    iput-object p2, p0, Lc/d/b/a/e/a/kc;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/kc;->a:Lc/d/b/a/e/a/mc;

    iget-object v1, p0, Lc/d/b/a/e/a/kc;->b:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/e/a/ob;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lc/d/b/a/e/a/dn;

    invoke-direct {v2}, Lc/d/b/a/e/a/dn;-><init>()V

    .line 2
    sget-object v3, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v3, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 3
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v3

    sget-object v4, Lc/d/b/a/e/a/e8;->p:Lc/d/b/a/e/a/s8;

    new-instance v5, Lc/d/b/a/e/a/lc;

    invoke-direct {v5, v0, v2}, Lc/d/b/a/e/a/lc;-><init>(Lc/d/b/a/e/a/mc;Lc/d/b/a/e/a/dn;)V

    invoke-virtual {v4, v3, v5}, Lc/d/b/a/e/a/s8;->b(Ljava/lang/String;Lc/d/b/a/e/a/r8;)V

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v4, "id"

    invoke-virtual {v0, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    check-cast v1, Lorg/json/JSONObject;

    const-string v3, "args"

    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "google.afma.activeView.handleUpdate"

    invoke-interface {p1, v1, v0}, Lc/d/b/a/e/a/qa;->t(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-object v2
.end method
