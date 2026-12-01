.class public final synthetic Lc/d/b/a/e/a/g10;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/us1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/us1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/g10;->a:Lc/d/b/a/e/a/us1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/g10;->a:Lc/d/b/a/e/a/us1;

    check-cast p1, Ljava/lang/Throwable;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/us1;->a(Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
