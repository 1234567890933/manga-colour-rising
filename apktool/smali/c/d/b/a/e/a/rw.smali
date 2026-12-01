.class public final Lc/d/b/a/e/a/rw;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/kw;


# instance fields
.field public final a:Lc/d/b/a/e/a/dk;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dk;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/rw;->a:Lc/d/b/a/e/a/dk;

    return-void
.end method


# virtual methods
.method public final u(Lorg/json/JSONObject;)V
    .locals 3

    const-string v0, "timestamp"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;)J

    move-result-wide v0

    const-string v2, "npa_reset"

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 p1, -0x1

    goto :goto_0

    :cond_0
    const-string v2, "npa"

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result p1

    :goto_0
    iget-object v2, p0, Lc/d/b/a/e/a/rw;->a:Lc/d/b/a/e/a/dk;

    .line 1
    iget-object v2, v2, Lc/d/b/a/e/a/dk;->b:Lc/d/b/a/e/a/bk;

    invoke-virtual {v2, p1, v0, v1}, Lc/d/b/a/e/a/bk;->a(IJ)V

    return-void
.end method
