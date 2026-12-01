.class public final Lc/d/b/a/e/a/lc;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/r8;


# instance fields
.field public final a:Lc/d/b/a/e/a/dn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mc;Lc/d/b/a/e/a/dn;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/lc;->a:Lc/d/b/a/e/a/dn;

    return-void
.end method


# virtual methods
.method public final t(Ljava/lang/String;)V
    .locals 2

    if-nez p1, :cond_0

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/lc;->a:Lc/d/b/a/e/a/dn;

    new-instance v0, Lc/d/b/a/e/a/qb;

    invoke-direct {v0}, Lc/d/b/a/e/a/qb;-><init>()V

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/lc;->a:Lc/d/b/a/e/a/dn;

    new-instance v1, Lc/d/b/a/e/a/qb;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/qb;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public final u(Lorg/json/JSONObject;)V
    .locals 1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/lc;->a:Lc/d/b/a/e/a/dn;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    iget-object v0, p0, Lc/d/b/a/e/a/lc;->a:Lc/d/b/a/e/a/dn;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    :catch_1
    return-void
.end method
