.class public final Lc/b/a/l/v/k;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/l/v/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/l/v/k$a;,
        Lc/b/a/l/v/k$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/l/v/n<",
        "Landroid/net/Uri;",
        "Ljava/io/File;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/l/v/k;->a:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/l/o;)Lc/b/a/l/v/n$a;
    .locals 1

    check-cast p1, Landroid/net/Uri;

    .line 1
    new-instance p2, Lc/b/a/l/v/n$a;

    new-instance p3, Lc/b/a/q/d;

    invoke-direct {p3, p1}, Lc/b/a/q/d;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lc/b/a/l/v/k$b;

    iget-object v0, p0, Lc/b/a/l/v/k;->a:Landroid/content/Context;

    invoke-direct {p4, v0, p1}, Lc/b/a/l/v/k$b;-><init>(Landroid/content/Context;Landroid/net/Uri;)V

    invoke-direct {p2, p3, p4}, Lc/b/a/l/v/n$a;-><init>(Lc/b/a/l/m;Lc/b/a/l/t/d;)V

    return-object p2
.end method

.method public b(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Landroid/net/Uri;

    .line 1
    invoke-static {p1}, Lb/v/c;->L(Landroid/net/Uri;)Z

    move-result p1

    return p1
.end method
