.class public Lc/b/a/l/v/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/l/v/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/l/v/b$d;,
        Lc/b/a/l/v/b$a;,
        Lc/b/a/l/v/b$c;,
        Lc/b/a/l/v/b$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/l/v/n<",
        "[BTData;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/l/v/b$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/l/v/b$b<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/b/a/l/v/b$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/l/v/b$b<",
            "TData;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/l/v/b;->a:Lc/b/a/l/v/b$b;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/l/o;)Lc/b/a/l/v/n$a;
    .locals 1

    check-cast p1, [B

    .line 1
    new-instance p2, Lc/b/a/l/v/n$a;

    new-instance p3, Lc/b/a/q/d;

    invoke-direct {p3, p1}, Lc/b/a/q/d;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lc/b/a/l/v/b$c;

    iget-object v0, p0, Lc/b/a/l/v/b;->a:Lc/b/a/l/v/b$b;

    invoke-direct {p4, p1, v0}, Lc/b/a/l/v/b$c;-><init>([BLc/b/a/l/v/b$b;)V

    invoke-direct {p2, p3, p4}, Lc/b/a/l/v/n$a;-><init>(Lc/b/a/l/m;Lc/b/a/l/t/d;)V

    return-object p2
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, [B

    const/4 p1, 0x1

    return p1
.end method
