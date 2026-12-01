.class public final Lc/d/b/a/e/a/q8;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/r8;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/dn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/q8;->a:Lc/d/b/a/e/a/dn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final t(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/q8;->a:Lc/d/b/a/e/a/dn;

    new-instance v1, Lc/d/b/a/e/a/qb;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/qb;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    return-void
.end method

.method public final u(Lorg/json/JSONObject;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/q8;->a:Lc/d/b/a/e/a/dn;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    return-void
.end method
