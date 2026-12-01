.class public final Lc/d/b/a/e/a/k9;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/b/i/b$b;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/dn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/k9;->a:Lc/d/b/a/e/a/dn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Lc/d/b/a/b/b;)V
    .locals 2

    iget-object p1, p0, Lc/d/b/a/e/a/k9;->a:Lc/d/b/a/e/a/dn;

    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Connection failed."

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    return-void
.end method
