.class public final Lc/d/b/a/e/a/cc;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/fn;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/dn;

.field public final synthetic b:Lc/d/b/a/e/a/hb;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dn;Lc/d/b/a/e/a/hb;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/cc;->a:Lc/d/b/a/e/a/dn;

    iput-object p2, p0, Lc/d/b/a/e/a/cc;->b:Lc/d/b/a/e/a/hb;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final zza()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/cc;->a:Lc/d/b/a/e/a/dn;

    new-instance v1, Lc/d/b/a/e/a/qb;

    const-string v2, "Unable to obtain a JavascriptEngine."

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/qb;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/cc;->b:Lc/d/b/a/e/a/hb;

    invoke-virtual {v0}, Lc/d/b/a/e/a/hb;->d()V

    return-void
.end method
