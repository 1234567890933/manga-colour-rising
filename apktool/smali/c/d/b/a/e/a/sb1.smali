.class public final synthetic Lc/d/b/a/e/a/sb1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ed1;


# static fields
.field public static final a:Lc/d/b/a/e/a/ed1;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/sb1;

    invoke-direct {v0}, Lc/d/b/a/e/a/sb1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/sb1;->a:Lc/d/b/a/e/a/ed1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/ym2;

    .line 1
    invoke-virtual {p1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v1, v0}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    return-void
.end method
