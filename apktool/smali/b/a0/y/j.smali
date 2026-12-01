.class public Lb/a0/y/j;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/a0/y/j$i;,
        Lb/a0/y/j$h;
    }
.end annotation


# static fields
.field public static a:Lb/s/k/a;

.field public static b:Lb/s/k/a;

.field public static c:Lb/s/k/a;

.field public static d:Lb/s/k/a;

.field public static e:Lb/s/k/a;

.field public static f:Lb/s/k/a;

.field public static g:Lb/s/k/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    new-instance v0, Lb/a0/y/j$a;

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lb/a0/y/j$a;-><init>(II)V

    sput-object v0, Lb/a0/y/j;->a:Lb/s/k/a;

    new-instance v0, Lb/a0/y/j$b;

    const/4 v1, 0x3

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lb/a0/y/j$b;-><init>(II)V

    sput-object v0, Lb/a0/y/j;->b:Lb/s/k/a;

    new-instance v0, Lb/a0/y/j$c;

    const/4 v1, 0x5

    invoke-direct {v0, v2, v1}, Lb/a0/y/j$c;-><init>(II)V

    sput-object v0, Lb/a0/y/j;->c:Lb/s/k/a;

    new-instance v0, Lb/a0/y/j$d;

    const/4 v1, 0x6

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Lb/a0/y/j$d;-><init>(II)V

    sput-object v0, Lb/a0/y/j;->d:Lb/s/k/a;

    new-instance v0, Lb/a0/y/j$e;

    const/16 v1, 0x8

    invoke-direct {v0, v2, v1}, Lb/a0/y/j$e;-><init>(II)V

    sput-object v0, Lb/a0/y/j;->e:Lb/s/k/a;

    new-instance v0, Lb/a0/y/j$f;

    const/16 v2, 0x9

    invoke-direct {v0, v1, v2}, Lb/a0/y/j$f;-><init>(II)V

    sput-object v0, Lb/a0/y/j;->f:Lb/s/k/a;

    new-instance v0, Lb/a0/y/j$g;

    const/16 v1, 0xb

    const/16 v2, 0xc

    invoke-direct {v0, v1, v2}, Lb/a0/y/j$g;-><init>(II)V

    sput-object v0, Lb/a0/y/j;->g:Lb/s/k/a;

    return-void
.end method
