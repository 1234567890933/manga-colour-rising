.class public final synthetic Lc/d/b/a/e/a/kh0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/tp1;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/kh0;->a:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/kh0;->a:Ljava/lang/String;

    check-cast p1, Lc/d/b/a/e/a/y4;

    new-instance v1, Lc/d/b/a/e/a/lh0;

    invoke-direct {v1, v0, p1}, Lc/d/b/a/e/a/lh0;-><init>(Ljava/lang/String;Lc/d/b/a/e/a/y4;)V

    return-object v1
.end method
