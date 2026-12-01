.class public final synthetic Lc/d/b/a/e/a/lu0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/tp1;


# static fields
.field public static final a:Lc/d/b/a/e/a/tp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/lu0;

    invoke-direct {v0}, Lc/d/b/a/e/a/lu0;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/lu0;->a:Lc/d/b/a/e/a/tp1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lc/d/b/a/e/a/uo2;

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
