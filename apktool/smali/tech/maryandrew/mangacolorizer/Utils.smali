.class public Ltech/maryandrew/mangacolorizer/Utils;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static a:Z = false

.field public static b:I = 0x0

.field public static c:Z = true

.field public static d:Ltech/maryandrew/mangacolorizer/Utils; = null

.field public static e:Ljava/util/Set; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static f:Ljava/util/HashMap; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static g:Ljava/util/ArrayList; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Le/a/a/c;",
            ">;"
        }
    .end annotation
.end field

.field public static h:Ljava/util/ArrayList; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Le/a/a/c;",
            ">;"
        }
    .end annotation
.end field

.field public static i:Le/a/a/c; = null

.field public static j:Z = false

.field public static k:[Ljava/lang/String;

.field public static l:Le/a/a/c;

.field public static m:I

.field public static n:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static o:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static p:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static q:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static r:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Le/a/a/c;",
            ">;"
        }
    .end annotation
.end field

.field public static s:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Le/a/a/c;",
            ">;"
        }
    .end annotation
.end field

.field public static t:Ljava/lang/String;

.field public static u:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "native-lib"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->g:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Ltech/maryandrew/mangacolorizer/Utils;->g:Ljava/util/ArrayList;

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Ltech/maryandrew/mangacolorizer/Utils;->g:Ljava/util/ArrayList;

    .line 2
    :cond_0
    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->h:Ljava/util/ArrayList;

    if-nez v0, :cond_1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Ltech/maryandrew/mangacolorizer/Utils;->h:Ljava/util/ArrayList;

    :cond_1
    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Long;)V
    .locals 5

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    .line 1
    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->i(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object v2

    sput-object v2, Ltech/maryandrew/mangacolorizer/Utils;->p:Ljava/util/HashMap;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "shared preferences"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    new-instance v3, Lc/d/e/i;

    invoke-direct {v3}, Lc/d/e/i;-><init>()V

    sget-object v4, Ltech/maryandrew/mangacolorizer/Utils;->p:Ljava/util/HashMap;

    invoke-virtual {v3, v4}, Lc/d/e/i;->f(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "name2TimeMapOP"

    invoke-interface {v2, v4, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 2
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    .line 3
    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->l(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object p2

    sput-object p2, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {p2, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    new-instance p1, Lc/d/e/i;

    invoke-direct {p1}, Lc/d/e/i;-><init>()V

    sget-object p2, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Lc/d/e/i;->f(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "time2NameMapOP"

    invoke-interface {p0, p2, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public static c([B)Ljava/lang/String;
    .locals 6

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    array-length v1, p0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_0

    aget-byte v4, p0, v3

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/Object;

    invoke-static {v4}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v4

    aput-object v4, v5, v2

    const-string v4, "%02x"

    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static d(Landroid/content/Context;)[I
    .locals 6

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const-string v1, "SHA-1"

    const/16 v2, 0x1c

    const/4 v3, 0x0

    if-lt v0, v2, :cond_0

    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    const/high16 v2, 0x8000000

    invoke-virtual {v0, p0, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0

    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signingInfo:Landroid/content/pm/SigningInfo;

    invoke-virtual {p0}, Landroid/content/pm/SigningInfo;->getApkContentsSigners()[Landroid/content/pm/Signature;

    move-result-object p0

    array-length v0, p0

    if-lez v0, :cond_1

    aget-object p0, p0, v3

    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/pm/Signature;->toByteArray()[B

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/security/MessageDigest;->update([B)V

    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    move-result-object p0

    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->c([B)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_3

    goto :goto_1

    :cond_0
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p0

    const-string v0, "tech.maryandrew.mangacolorizer"

    const/16 v2, 0x40

    invoke-virtual {p0, v0, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0

    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    array-length v0, p0

    if-lez v0, :cond_1

    aget-object p0, p0, v3

    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/pm/Signature;->toByteArray()[B

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/security/MessageDigest;->update([B)V

    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    move-result-object p0

    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->c([B)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object p0
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "exception"

    goto :goto_0

    :catch_1
    move-exception p0

    invoke-virtual {p0}, Ljava/security/NoSuchAlgorithmException;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "no such an algorithm"

    goto :goto_0

    :catch_2
    move-exception p0

    invoke-virtual {p0}, Landroid/content/pm/PackageManager$NameNotFoundException;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "name not found"

    :goto_0
    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :catch_3
    :cond_1
    const-string p0, ""

    :goto_1
    const/16 v0, 0x14

    new-array v1, v0, [I

    .line 2
    fill-array-data v1, :array_0

    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v4, 0x34

    if-ne v2, v4, :cond_2

    new-array v2, v0, [I

    fill-array-data v2, :array_1

    move v4, v3

    :goto_2
    if-ge v4, v0, :cond_2

    aget v5, v2, v4

    aput v5, v1, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_2
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v4, 0x42

    if-ne v2, v4, :cond_3

    const/4 v2, 0x1

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v4, 0x39

    if-ne v2, v4, :cond_3

    new-array v2, v0, [I

    fill-array-data v2, :array_2

    move v4, v3

    :goto_3
    if-ge v4, v0, :cond_3

    aget v5, v2, v4

    aput v5, v1, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_3
    new-array v2, v0, [I

    :goto_4
    if-ge v3, v0, :cond_4

    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    mul-int/lit8 v4, v4, 0x63

    aget v5, v1, v3

    add-int/2addr v4, v5

    mul-int/lit8 v4, v4, -0x1

    aput v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_4
    return-object v2

    :array_0
    .array-data 4
        0x56ef15
        0x3b9aaeed
        -0x13b9
        0x5ea9d0
        0x711f29
        0x33cd99
        0x2e5339
        0x6a0fb4
        0x857e95
        0x48cd69
        0x4e2d66
        0xa0cb64
        0x577bd5
        0x3990a8
        0x700bf8
        0x81f36c
        0x743cc8
        0x8630d0
        0x75dd09
        -0x1356
    .end array-data

    :array_1
    .array-data 4
        0x56f47f
        0x3b9aaeed
        -0x160b
        0x5ea403
        0x711a22
        0x33ce5f
        0x2e5462
        0x6a0f51
        0x858339
        0x48d081
        0x4e3396
        0xa0c65d
        0x577b72
        0x39894f
        0x7005c8
        0x81fbee
        0x74435b
        0x863133
        0x75dd09
        -0x1923
    .end array-data

    :array_2
    .array-data 4
        -0x572221
        -0x3b9ae00a
        -0x1aaf
        -0x5ed8fe
        -0x714f80
        -0x33fd8d
        -0x2e7dc3
        -0x6a35fd
        -0x85b456
        -0x48fd5d
        -0x4e597c
        -0xa0fb58
        -0x57a1bb
        -0x39bd21
        -0x703307
        -0x822804
        -0x746acd
        -0x865f38
        -0x760541
        -0x12f3
    .end array-data
.end method

.method public static e(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    sget-object v0, Landroid/os/Environment;->DIRECTORY_PICTURES:Ljava/lang/String;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p0

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->t:Ljava/lang/String;

    return-object p0
.end method

.method public static f()Ltech/maryandrew/mangacolorizer/Utils;
    .locals 1

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->d:Ltech/maryandrew/mangacolorizer/Utils;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ltech/maryandrew/mangacolorizer/Utils;

    invoke-direct {v0}, Ltech/maryandrew/mangacolorizer/Utils;-><init>()V

    sput-object v0, Ltech/maryandrew/mangacolorizer/Utils;->d:Ltech/maryandrew/mangacolorizer/Utils;

    return-object v0
.end method

.method public static g(Landroid/content/Context;)Le/a/a/c;
    .locals 3

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->l:Le/a/a/c;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    const-string v1, "shared preferences"

    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    new-instance v0, Lc/d/e/i;

    invoke-direct {v0}, Lc/d/e/i;-><init>()V

    const/4 v1, 0x0

    const-string v2, "lastReadBook"

    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v1, Ltech/maryandrew/mangacolorizer/Utils$d;

    invoke-direct {v1}, Ltech/maryandrew/mangacolorizer/Utils$d;-><init>()V

    .line 1
    iget-object v1, v1, Lc/d/e/b0/a;->b:Ljava/lang/reflect/Type;

    .line 2
    invoke-virtual {v0, p0, v1}, Lc/d/e/i;->b(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Le/a/a/c;

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->l:Le/a/a/c;

    return-object p0
.end method

.method public static h(Landroid/content/Context;)Ljava/util/HashMap;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->n:Ljava/util/HashMap;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    const-string v1, "shared preferences"

    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    new-instance v0, Lc/d/e/i;

    invoke-direct {v0}, Lc/d/e/i;-><init>()V

    const/4 v1, 0x0

    const-string v2, "name2TimeMap"

    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v1, Ltech/maryandrew/mangacolorizer/Utils$e;

    invoke-direct {v1}, Ltech/maryandrew/mangacolorizer/Utils$e;-><init>()V

    .line 1
    iget-object v1, v1, Lc/d/e/b0/a;->b:Ljava/lang/reflect/Type;

    .line 2
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    sput-object v2, Ltech/maryandrew/mangacolorizer/Utils;->n:Ljava/util/HashMap;

    invoke-virtual {v0, p0, v1}, Lc/d/e/i;->b(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/HashMap;

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->n:Ljava/util/HashMap;

    :cond_0
    sget-object p0, Ltech/maryandrew/mangacolorizer/Utils;->n:Ljava/util/HashMap;

    if-nez p0, :cond_1

    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->n:Ljava/util/HashMap;

    :cond_1
    sget-object p0, Ltech/maryandrew/mangacolorizer/Utils;->n:Ljava/util/HashMap;

    return-object p0
.end method

.method public static i(Landroid/content/Context;)Ljava/util/HashMap;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->p:Ljava/util/HashMap;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    const-string v1, "shared preferences"

    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    new-instance v0, Lc/d/e/i;

    invoke-direct {v0}, Lc/d/e/i;-><init>()V

    const/4 v1, 0x0

    const-string v2, "name2TimeMapOP"

    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v1, Ltech/maryandrew/mangacolorizer/Utils$b;

    invoke-direct {v1}, Ltech/maryandrew/mangacolorizer/Utils$b;-><init>()V

    .line 1
    iget-object v1, v1, Lc/d/e/b0/a;->b:Ljava/lang/reflect/Type;

    .line 2
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    sput-object v2, Ltech/maryandrew/mangacolorizer/Utils;->p:Ljava/util/HashMap;

    invoke-virtual {v0, p0, v1}, Lc/d/e/i;->b(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/HashMap;

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->p:Ljava/util/HashMap;

    :cond_0
    sget-object p0, Ltech/maryandrew/mangacolorizer/Utils;->p:Ljava/util/HashMap;

    if-nez p0, :cond_1

    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->p:Ljava/util/HashMap;

    :cond_1
    sget-object p0, Ltech/maryandrew/mangacolorizer/Utils;->p:Ljava/util/HashMap;

    return-object p0
.end method

.method public static j(Landroid/content/Context;)Z
    .locals 5

    const-string v0, "shared preferences"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    new-instance v2, Lc/d/e/i;

    invoke-direct {v2}, Lc/d/e/i;-><init>()V

    const-string v3, "nightMode"

    const/4 v4, 0x0

    invoke-interface {v0, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    invoke-virtual {v2, v0, v3}, Lc/d/e/i;->b(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_2

    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    iget p0, p0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 p0, p0, 0x30

    if-eqz p0, :cond_1

    const/16 v4, 0x10

    if-eq p0, v4, :cond_1

    const/16 v1, 0x20

    if-eq p0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x1

    return p0

    :cond_1
    return v1

    :cond_2
    :goto_0
    invoke-virtual {v2, v0, v3}, Lc/d/e/i;->b(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method public static k(Landroid/content/Context;)Ljava/util/HashMap;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/HashMap<",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->o:Ljava/util/HashMap;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    const-string v1, "shared preferences"

    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    new-instance v0, Lc/d/e/i;

    invoke-direct {v0}, Lc/d/e/i;-><init>()V

    const/4 v1, 0x0

    const-string v2, "time2NameMap"

    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v1, Ltech/maryandrew/mangacolorizer/Utils$f;

    invoke-direct {v1}, Ltech/maryandrew/mangacolorizer/Utils$f;-><init>()V

    .line 1
    iget-object v1, v1, Lc/d/e/b0/a;->b:Ljava/lang/reflect/Type;

    .line 2
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    sput-object v2, Ltech/maryandrew/mangacolorizer/Utils;->o:Ljava/util/HashMap;

    invoke-virtual {v0, p0, v1}, Lc/d/e/i;->b(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/HashMap;

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->o:Ljava/util/HashMap;

    if-nez p0, :cond_0

    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->o:Ljava/util/HashMap;

    :cond_0
    sget-object p0, Ltech/maryandrew/mangacolorizer/Utils;->o:Ljava/util/HashMap;

    return-object p0
.end method

.method public static l(Landroid/content/Context;)Ljava/util/HashMap;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/HashMap<",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    const-string v1, "shared preferences"

    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    new-instance v0, Lc/d/e/i;

    invoke-direct {v0}, Lc/d/e/i;-><init>()V

    const/4 v1, 0x0

    const-string v2, "time2NameMapOP"

    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v1, Ltech/maryandrew/mangacolorizer/Utils$c;

    invoke-direct {v1}, Ltech/maryandrew/mangacolorizer/Utils$c;-><init>()V

    .line 1
    iget-object v1, v1, Lc/d/e/b0/a;->b:Ljava/lang/reflect/Type;

    .line 2
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    sput-object v2, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    invoke-virtual {v0, p0, v1}, Lc/d/e/i;->b(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/HashMap;

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    if-nez p0, :cond_0

    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    :cond_0
    sget-object p0, Ltech/maryandrew/mangacolorizer/Utils;->q:Ljava/util/HashMap;

    return-object p0
.end method

.method public static m(Landroid/content/Context;)Ljava/nio/MappedByteBuffer;
    .locals 8

    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p0

    const-string v0, "tflite_model_dir/increaseRes.tflite"

    invoke-virtual {p0, v0}, Landroid/content/res/AssetManager;->openFd(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    move-result-object p0

    new-instance v0, Ljava/io/FileInputStream;

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    invoke-virtual {v0}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    move-result-object v2

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    move-result-wide v4

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getDeclaredLength()J

    move-result-wide v6

    sget-object v3, Ljava/nio/channels/FileChannel$MapMode;->READ_ONLY:Ljava/nio/channels/FileChannel$MapMode;

    invoke-virtual/range {v2 .. v7}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    move-result-object p0

    return-object p0
.end method

.method public static n(Landroid/content/Context;)Ljava/nio/MappedByteBuffer;
    .locals 8

    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p0

    const-string v0, "tflite_model_dir/model.tflite"

    invoke-virtual {p0, v0}, Landroid/content/res/AssetManager;->openFd(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    move-result-object p0

    new-instance v0, Ljava/io/FileInputStream;

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    invoke-virtual {v0}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    move-result-object v2

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    move-result-wide v4

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getDeclaredLength()J

    move-result-wide v6

    sget-object v3, Ljava/nio/channels/FileChannel$MapMode;->READ_ONLY:Ljava/nio/channels/FileChannel$MapMode;

    invoke-virtual/range {v2 .. v7}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    move-result-object p0

    return-object p0
.end method

.method public static o(Landroid/content/Context;)V
    .locals 8

    sget-object v0, Landroid/os/Environment;->DIRECTORY_PICTURES:Ljava/lang/String;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    new-instance v0, Ljava/io/File;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "/Comic/"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->g:Ljava/util/ArrayList;

    sget-object p0, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    if-nez p0, :cond_0

    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object p0

    array-length p0, p0

    if-lez p0, :cond_4

    invoke-virtual {v0}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object p0

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->k:[Ljava/lang/String;

    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    sget-object v3, Ltech/maryandrew/mangacolorizer/Utils;->k:[Ljava/lang/String;

    array-length v4, v3

    if-ge v2, v4, :cond_1

    aget-object v3, v3, v2

    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v4

    sget-object v5, Ltech/maryandrew/mangacolorizer/Utils;->k:[Ljava/lang/String;

    aget-object v5, v5, v2

    invoke-virtual {p0, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v4, Ltech/maryandrew/mangacolorizer/Utils;->k:[Ljava/lang/String;

    aput-object v3, v4, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-static {v3}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    sget-object v2, Ltech/maryandrew/mangacolorizer/Utils;->k:[Ljava/lang/String;

    array-length v2, v2

    :goto_1
    if-ge v1, v2, :cond_4

    sget-object v3, Ltech/maryandrew/mangacolorizer/Utils;->k:[Ljava/lang/String;

    aget-object v3, v3, v1

    invoke-virtual {p0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    sget-object v4, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    new-instance v4, Ljava/io/File;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "/"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_2

    goto :goto_2

    :cond_2
    new-instance v4, Ljava/io/File;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object v4

    array-length v4, v4

    sget-object v5, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v5, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    new-instance v4, Le/a/a/c;

    invoke-direct {v4, v3}, Le/a/a/c;-><init>(Ljava/lang/String;)V

    sget-object v5, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    invoke-virtual {v5, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    sget-object v3, Ltech/maryandrew/mangacolorizer/Utils;->g:Ljava/util/ArrayList;

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    return-void
.end method

.method public static p(Le/a/a/c;Landroid/content/Context;)Z
    .locals 1

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->h:Ljava/util/ArrayList;

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->e:Ljava/util/Set;

    .line 1
    iget-object p0, p0, Le/a/a/c;->a:Ljava/lang/String;

    .line 2
    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    const/4 p0, 0x0

    const-string v0, "shared preferences"

    invoke-virtual {p1, v0, p0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    new-instance p1, Lc/d/e/i;

    invoke-direct {p1}, Lc/d/e/i;-><init>()V

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->e:Ljava/util/Set;

    invoke-virtual {p1, v0}, Lc/d/e/i;->f(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "favBookNames"

    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    const/4 p0, 0x1

    return p0
.end method

.method public static q(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 2

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p1

    const/4 v1, 0x1

    invoke-static {p0, v0, p1, v1}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method public static r(Landroid/content/Context;Z)V
    .locals 2

    sput-boolean p1, Ltech/maryandrew/mangacolorizer/Utils;->u:Z

    const-string v0, "shared preferences"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "isConvertingToHighRes"

    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public static s(Le/a/a/c;Landroid/content/Context;)V
    .locals 1

    sput-object p0, Ltech/maryandrew/mangacolorizer/Utils;->l:Le/a/a/c;

    const-string p0, "shared preferences"

    const/4 v0, 0x0

    invoke-virtual {p1, p0, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    new-instance p1, Lc/d/e/i;

    invoke-direct {p1}, Lc/d/e/i;-><init>()V

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->l:Le/a/a/c;

    invoke-virtual {p1, v0}, Lc/d/e/i;->f(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "lastReadBook"

    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public static t(ILandroid/content/Context;)V
    .locals 2

    sput p0, Ltech/maryandrew/mangacolorizer/Utils;->m:I

    const-string v0, "shared preferences"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    const-string v0, "lastSorted"

    invoke-interface {p1, v0, p0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public static u(Lb/m/b/p;Landroid/content/Context;)V
    .locals 5

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    :try_start_0
    invoke-static {p1}, Ltech/maryandrew/mangacolorizer/Utils;->j(Landroid/content/Context;)Z

    move-result p1

    const v1, 0x7f0600e6

    const/high16 v2, -0x80000000

    const/16 v3, 0x1e

    const/16 v4, 0x8

    if-nez p1, :cond_1

    if-ge v0, v3, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    const/16 v0, 0x2000

    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1, v2}, Landroid/view/Window;->addFlags(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/Window;->setStatusBarColor(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getWindowInsetsController()Landroid/view/WindowInsetsController;

    move-result-object p0

    invoke-interface {p0, v4, v4}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    if-ge v0, v3, :cond_2

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    :cond_2
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/Window;->setStatusBarColor(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getWindowInsetsController()Landroid/view/WindowInsetsController;

    move-result-object p0

    invoke-interface {p0, p1, v4}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_0
    return-void
.end method

.method public static v(Lb/b/c/g;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 24

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    const v2, 0x2dc6c0

    new-array v2, v2, [I

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v11

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v12

    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/4 v4, 0x1

    invoke-virtual {v0, v3, v4}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object v13

    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/16 v4, 0x5dc

    const/16 v5, 0x7d0

    invoke-static {v4, v5, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    invoke-static {v0, v3}, Ltech/maryandrew/mangacolorizer/Utils;->q(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v15

    move-object/from16 v0, p1

    invoke-static {v0, v3}, Ltech/maryandrew/mangacolorizer/Utils;->q(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v0

    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/16 v5, 0x1068

    invoke-static {v4, v5, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v14

    const/4 v5, 0x0

    const/16 v6, 0x5dc

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v9, 0x5dc

    const/16 v10, 0x7d0

    move-object v3, v15

    move-object v4, v2

    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    const/16 v8, 0x7d0

    move-object v3, v14

    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    const/4 v8, 0x0

    move-object v3, v0

    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    move-object v3, v14

    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    const v0, 0x493e0

    :try_start_0
    new-array v0, v0, [I

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v2

    const-string v3, "tflite_model_dir/highResWaterMark.png"

    invoke-virtual {v2, v3}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v2

    invoke-static {v2}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v2

    const/4 v4, 0x0

    const/16 v5, 0x5dc

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x5dc

    const/16 v9, 0xc8

    move-object v3, v0

    invoke-virtual/range {v2 .. v9}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    const/16 v18, 0x0

    const/16 v19, 0x5dc

    const/16 v20, 0x0

    const/16 v21, 0xfa0

    const/16 v22, 0x5dc

    const/16 v23, 0xc8

    move-object/from16 v16, v14

    move-object/from16 v17, v0

    invoke-virtual/range {v16 .. v23}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    :goto_0
    const/4 v2, 0x0

    :try_start_1
    new-instance v0, Ld/a/a/d;

    invoke-static/range {p0 .. p0}, Ltech/maryandrew/mangacolorizer/Utils;->m(Landroid/content/Context;)Ljava/nio/MappedByteBuffer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/nio/MappedByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    move-result-object v3

    invoke-direct {v0, v3}, Ld/a/a/d;-><init>(Ljava/nio/ByteBuffer;)V

    invoke-virtual {v0, v2}, Ld/a/a/f;->c(I)Ld/a/a/h;

    move-result-object v3

    check-cast v3, Lorg/tensorflow/lite/TensorImpl;

    .line 1
    iget-object v3, v3, Lorg/tensorflow/lite/TensorImpl;->b:Ld/a/a/a;

    .line 2
    new-instance v4, Ld/a/a/j/a/c;

    invoke-direct {v4, v3}, Ld/a/a/j/a/c;-><init>(Ld/a/a/a;)V

    invoke-virtual {v4, v14}, Ld/a/a/j/a/c;->b(Landroid/graphics/Bitmap;)V

    invoke-virtual {v0, v2}, Ld/a/a/f;->d(I)Ld/a/a/h;

    move-result-object v3

    check-cast v3, Lorg/tensorflow/lite/TensorImpl;

    .line 3
    iget-object v3, v3, Lorg/tensorflow/lite/TensorImpl;->c:[I

    .line 4
    invoke-virtual {v0, v2}, Ld/a/a/f;->d(I)Ld/a/a/h;

    move-result-object v5

    check-cast v5, Lorg/tensorflow/lite/TensorImpl;

    .line 5
    iget-object v5, v5, Lorg/tensorflow/lite/TensorImpl;->b:Ld/a/a/a;

    .line 6
    invoke-static {v3, v5}, Ld/a/a/j/b/a;->d([ILd/a/a/a;)Ld/a/a/j/b/a;

    move-result-object v3

    invoke-virtual {v4}, Ld/a/a/j/a/c;->a()Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    move-result-object v4

    .line 7
    iget-object v5, v3, Ld/a/a/j/b/a;->a:Ljava/nio/ByteBuffer;

    .line 8
    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    move-result-object v5

    invoke-virtual {v0, v4, v5}, Ld/a/a/f;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3}, Ld/a/a/j/b/a;->f()[I

    move-result-object v0

    const/16 v16, 0x0

    const/16 v17, 0x5dc

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x5dc

    const/16 v21, 0x7d0

    move-object v14, v15

    move-object v3, v15

    move-object v15, v0

    invoke-virtual/range {v14 .. v21}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v12, v11, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-static {v3, v0}, Ltech/maryandrew/mangacolorizer/Utils;->q(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v0

    return-object v0

    :catch_1
    move-exception v0

    goto :goto_1

    :catch_2
    move-exception v0

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    invoke-static {v1, v2}, Ltech/maryandrew/mangacolorizer/Utils;->r(Landroid/content/Context;Z)V

    new-instance v0, Ltech/maryandrew/mangacolorizer/Utils$a;

    invoke-direct {v0, v1}, Ltech/maryandrew/mangacolorizer/Utils$a;-><init>(Lb/b/c/g;)V

    invoke-virtual {v1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-object v13
.end method


# virtual methods
.method public b(Le/a/a/c;Landroid/content/Context;)Z
    .locals 1

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->h:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->e:Ljava/util/Set;

    .line 1
    iget-object p1, p1, Le/a/a/c;->a:Ljava/lang/String;

    .line 2
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const-string p1, "shared preferences"

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    new-instance p2, Lc/d/e/i;

    invoke-direct {p2}, Lc/d/e/i;-><init>()V

    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->e:Ljava/util/Set;

    invoke-virtual {p2, v0}, Lc/d/e/i;->f(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "favBookNames"

    invoke-interface {p1, v0, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    const/4 p1, 0x1

    return p1
.end method

.method public native blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;F)V
.end method
